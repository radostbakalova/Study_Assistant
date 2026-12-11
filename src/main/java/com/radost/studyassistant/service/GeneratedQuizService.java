package com.radost.studyassistant.service;

import com.radost.studyassistant.exception.ResourceNotFoundException;
import com.radost.studyassistant.generator.QuizGenerator;
import com.radost.studyassistant.mapper.GeneratedQuizMapper;
import com.radost.studyassistant.model.dto.GeneratedQuizDTO;
import com.radost.studyassistant.model.dto.QuizResultDTO;
import com.radost.studyassistant.model.request.GenerateQuizRequest;
import com.radost.studyassistant.model.request.SubmitQuizRequest;
import com.radost.studyassistant.model.entity.GeneratedQuestion;
import com.radost.studyassistant.model.entity.GeneratedQuiz;
import com.radost.studyassistant.model.entity.Material;
import com.radost.studyassistant.model.entity.Progress;
import com.radost.studyassistant.repository.MaterialRepository;
import com.radost.studyassistant.repository.ProgressRepository;
import com.radost.studyassistant.store.PendingQuizStore;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class GeneratedQuizService {

    private final MaterialRepository materialRepository;
    private final ProgressRepository progressRepository;
    private final PendingQuizStore store;
    private final QuizGenerator quizGenerator;
    private final GeneratedQuizMapper quizMapper;

    public GeneratedQuizService(MaterialRepository materialRepository,
                       ProgressRepository progressRepository,
                       PendingQuizStore store,
                       QuizGenerator quizGenerator,
                       GeneratedQuizMapper quizMapper) {
        this.materialRepository = materialRepository;
        this.progressRepository = progressRepository;
        this.store = store;
        this.quizGenerator = quizGenerator;
        this.quizMapper = quizMapper;
    }

    //@Transactional(readOnly = true)
    public GeneratedQuizDTO generate(Long userId, Long materialId, GenerateQuizRequest request) {
        Material material = findMaterial(userId, materialId);

        List<GeneratedQuestion> questions =
                quizGenerator.generate(material.getTitle(), material.getContent(), request.numberOfQuestions());
        if (questions.isEmpty()) {
            throw new IllegalStateException("The generator returned no questions.");
        }

        GeneratedQuiz quiz = new GeneratedQuiz(UUID.randomUUID().toString(),
                userId, materialId, questions, Instant.now());
        store.save(quiz);
        return quizMapper.toDTO(quiz, material.getTitle());
    }

    //@Transactional
    public QuizResultDTO submit(Long userId, String quizId, SubmitQuizRequest request) {
        GeneratedQuiz quiz = store.take(quizId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found or expired."));
        Material material = findMaterial(userId, quiz.materialId());

        int correct = 0;
        for (GeneratedQuestion question : quiz.questions()) {
            Integer chosen = request.answers().get(question.id());
            if (chosen != null && chosen == question.correctIndex()) {
                correct++;
            }
        }
        int total = quiz.questions().size();
        int score = correct * 100 / total;

        Progress progress = progressRepository.findByMaterialId(material.getId())
                .orElseThrow(() -> new IllegalStateException(
                        "Progress missing for material " + material.getId()));

        Integer previousScore = progress.getLastScore();
        progress.recordResult(score);
        store.remove(quizId);

        return quizMapper.toResultDTO(correct, total, score, previousScore, progress);
    }

    private Material findMaterial(Long userId, Long materialId) {
        return materialRepository.findByIdAndOwnerId(materialId, userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Material with " + materialId + " not found for user with " + userId));
    }
}
