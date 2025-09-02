package com.example.utils;

import javafx.scene.control.TextField;

public class MaskUtil {

    private static boolean isUpdating = false;

    public static void applyCgmMask(TextField textField) {
        textField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (isUpdating) {
                return;
            }
            String cleanValue = newValue.replaceAll("[^\\d]", "");
            if (cleanValue.length() > 6) {
                cleanValue = cleanValue.substring(0, 6);
            }
            updateTextField(textField, cleanValue);
        });
    }

    public static void applyCpfMask(TextField textField) {
        textField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (isUpdating) {
                return;
            }
            String cleanValue = newValue.replaceAll("[^\\d]", "");
            StringBuilder maskedValue = new StringBuilder();

            if (cleanValue.length() > 0) {
                if (cleanValue.length() > 11) {
                    cleanValue = cleanValue.substring(0, 11);
                }

                for (int i = 0; i < cleanValue.length(); i++) {
                    maskedValue.append(cleanValue.charAt(i));
                    if (i == 2 || i == 5) {
                        maskedValue.append(".");
                    } else if (i == 8) {
                        maskedValue.append("-");
                    }
                }
            }
            updateTextField(textField, maskedValue.toString());
        });
    }

    public static void applyPhoneMask(TextField textField) {
        textField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (isUpdating) {
                return;
            }
            String cleanValue = newValue.replaceAll("[^\\d]", "");
            StringBuilder maskedValue = new StringBuilder();

            if (cleanValue.length() > 0) {
                if (cleanValue.length() > 11) {
                    cleanValue = cleanValue.substring(0, 11);
                }

                if (cleanValue.length() > 0) {
                    maskedValue.append("(");
                    if (cleanValue.length() > 2) {
                        maskedValue.append(cleanValue.substring(0, 2)).append(")");
                        if (cleanValue.length() > 3) {
                            maskedValue.append(" ");
                            if (cleanValue.length() > 7) { // (XX) XXXXX-XXXX
                                maskedValue.append(cleanValue.substring(2, 7)).append("-").append(cleanValue.substring(7));
                            } else { // (XX) XXXX-XXXX
                                maskedValue.append(cleanValue.substring(2));
                            }
                        } else {
                            maskedValue.append(cleanValue.substring(2));
                        }
                    } else {
                        maskedValue.append(cleanValue);
                    }
                }
            }
            updateTextField(textField, maskedValue.toString());
        });
    }

    public static void applyUppercase(TextField textField) {
        textField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (isUpdating) {
                return;
            }
            if (newValue != null) {
                updateTextField(textField, newValue.toUpperCase());
            }
        });
    }

    private static void updateTextField(TextField textField, String newText) {
        if (!textField.getText().equals(newText)) {
            isUpdating = true;
            textField.setText(newText);
            isUpdating = false;
        }
    }

    public static String formatCpf(String cpf) {
        if (cpf == null || cpf.isEmpty()) {
            return "";
        }
        String cleanValue = cpf.replaceAll("[^\\d]", "");
        if (cleanValue.length() > 11) {
            cleanValue = cleanValue.substring(0, 11);
        }
        StringBuilder maskedValue = new StringBuilder();
        for (int i = 0; i < cleanValue.length(); i++) {
            maskedValue.append(cleanValue.charAt(i));
            if (i == 2 || i == 5) {
                maskedValue.append(".");
            } else if (i == 8) {
                maskedValue.append("-");
            }
        }
        return maskedValue.toString();
    }

    public static String formatPhone(String phone) {
        if (phone == null || phone.isEmpty()) {
            return "";
        }
        String cleanValue = phone.replaceAll("[^\\d]", "");
        if (cleanValue.length() > 11) {
            cleanValue = cleanValue.substring(0, 11);
        }
        StringBuilder maskedValue = new StringBuilder();
        if (cleanValue.length() > 0) {
            maskedValue.append("(");
            if (cleanValue.length() > 2) {
                maskedValue.append(cleanValue.substring(0, 2)).append(")");
                if (cleanValue.length() > 3) {
                    maskedValue.append(" ");
                    if (cleanValue.length() > 7) { // (XX) XXXXX-XXXX
                        maskedValue.append(cleanValue.substring(2, 7)).append("-").append(cleanValue.substring(7));
                    } else { // (XX) XXXX-XXXX
                        maskedValue.append(cleanValue.substring(2));
                    }
                } else {
                    maskedValue.append(cleanValue.substring(2));
                }
            } else {
                maskedValue.append(cleanValue);
            }
        }
        return maskedValue.toString();
    }

    public static String formatUppercase(String text) {
        if (text == null) {
            return "";
        }
        return text.toUpperCase();
    }

    public static String formatCgm(String text) {
        if (text == null) {
            return "";
        }

        String cleanValue = text.replaceAll("[^\\d]", "");
        if (cleanValue.length() > 6) {
            cleanValue = cleanValue.substring(0, 6);
        }
        return cleanValue;
    }
}
