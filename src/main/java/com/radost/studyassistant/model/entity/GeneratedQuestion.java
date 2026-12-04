package com.radost.studyassistant.model.entity;

import java.util.List;

public record GeneratedQuestion(int id, String text, List<String> options, int correctIndex) {
}
