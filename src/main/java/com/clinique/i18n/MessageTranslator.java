package com.clinique.i18n;

import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Traduit en anglais les messages français renvoyés par l'API (succès, erreurs, validation)
 * lorsque la requête envoie l'en-tête Accept-Language: en.
 * Le français reste la langue source : un message inconnu est renvoyé tel quel.
 */
public final class MessageTranslator {

    private static final Map<String, String> EXACT = Map.ofEntries(
            Map.entry("Inscription réussie.", "Registration successful."),
            Map.entry("Connexion réussie.", "Signed in successfully."),
            Map.entry("Dossier créé.", "Record created."),
            Map.entry("Mes dossiers.", "My records."),
            Map.entry("Tous les dossiers.", "All records."),
            Map.entry("Mes dossiers médecin.", "Doctor's records."),
            Map.entry("Médecin créé.", "Doctor created."),
            Map.entry("Liste des médecins.", "List of doctors."),
            Map.entry("Médecin trouvé.", "Doctor found."),
            Map.entry("Médecins filtrés.", "Doctors filtered."),
            Map.entry("Médecin mis à jour.", "Doctor updated."),
            Map.entry("Médecin désactivé.", "Doctor deactivated."),
            Map.entry("Ordonnance créée.", "Prescription created."),
            Map.entry("Mes ordonnances.", "My prescriptions."),
            Map.entry("Toutes les ordonnances.", "All prescriptions."),
            Map.entry("Ordonnances médecin.", "Doctor's prescriptions."),
            Map.entry("Liste des patients.", "List of patients."),
            Map.entry("Patient créé.", "Patient created."),
            Map.entry("Patient trouvé.", "Patient found."),
            Map.entry("Rendez-vous créé.", "Appointment created."),
            Map.entry("Tous les rendez-vous.", "All appointments."),
            Map.entry("Rendez-vous confirmé.", "Appointment confirmed."),
            Map.entry("Rendez-vous annulé.", "Appointment cancelled."),
            Map.entry("Rendez-vous terminé.", "Appointment completed."),
            Map.entry("Rendez-vous.", "Appointment."),
            Map.entry("Profil.", "Profile."),
            Map.entry("Ordonnances.", "Prescriptions."),
            Map.entry("Ordonnance.", "Prescription."),
            Map.entry("Dossiers.", "Records."),
            Map.entry("Dossier.", "Record."),
            Map.entry("Disponibilités.", "Availability."),
            Map.entry("Un compte avec cet email existe déjà.", "An account with this email already exists."),
            Map.entry("Identifiants invalides.", "Invalid credentials."),
            Map.entry("Email ou mot de passe incorrect.", "Incorrect email or password."),
            Map.entry("Une erreur interne s'est produite.", "An internal error occurred."),
            Map.entry("Erreurs de validation", "Validation errors"),
            Map.entry("Accès refusé à ce dossier médical.", "Access denied to this medical record."),
            Map.entry("Accès refusé à cette ordonnance.", "Access denied to this prescription."),
            Map.entry("Accès refusé.", "Access denied."),
            Map.entry("Accès refusé à ce rendez-vous.", "Access denied to this appointment."),
            Map.entry("Impossible de créer une ordonnance pour un rendez-vous annulé.", "Cannot create a prescription for a cancelled appointment."),
            Map.entry("Vous ne pouvez créer une ordonnance que pour vos propres rendez-vous.", "You can only create a prescription for your own appointments."),
            Map.entry("L'ID du patient est obligatoire pour l'admin.", "The patient ID is required for the admin."),
            Map.entry("Vous ne pouvez confirmer que vos propres rendez-vous.", "You can only confirm your own appointments."),
            Map.entry("Seul un rendez-vous PLANIFIÉ peut être confirmé.", "Only a SCHEDULED appointment can be confirmed."),
            Map.entry("Vous ne pouvez annuler que vos propres rendez-vous.", "You can only cancel your own appointments."),
            Map.entry("Vous ne pouvez terminer que vos propres rendez-vous.", "You can only complete your own appointments."),
            Map.entry("Seul un rendez-vous CONFIRMÉ peut être marqué comme terminé.", "Only a CONFIRMED appointment can be marked as completed."),
            Map.entry("Ce médecin n'a pas d'horaire de travail défini.", "This doctor has no working hours defined."),
            Map.entry("Conflit de rendez-vous: ce créneau est déjà occupé.", "Appointment conflict: this time slot is already taken."),
            Map.entry("Le mot de passe est obligatoire pour créer un médecin.", "A password is required to create a doctor."),
            Map.entry("Cet email est déjà utilisé.", "This email is already in use."),
            Map.entry("Format d'email invalide", "Invalid email format"),
            Map.entry("L'email est obligatoire", "Email is required"),
            Map.entry("Le mot de passe est obligatoire", "Password is required"),
            Map.entry("Le nom est obligatoire", "Last name is required"),
            Map.entry("Le prénom est obligatoire", "First name is required"),
            Map.entry("Le mot de passe doit contenir au moins 6 caractères", "Password must be at least 6 characters"),
            Map.entry("La date de naissance est obligatoire", "Date of birth is required"),
            Map.entry("L'ID du patient est obligatoire", "Patient ID is required"),
            Map.entry("La spécialité est obligatoire", "Specialty is required"),
            Map.entry("L'heure de début de travail est obligatoire", "Work start time is required"),
            Map.entry("L'heure de fin de travail est obligatoire", "Work end time is required"),
            Map.entry("L'ID du rendez-vous est obligatoire", "Appointment ID is required"),
            Map.entry("Les médicaments sont obligatoires", "Medications are required"),
            Map.entry("La posologie est obligatoire", "Dosage is required"),
            Map.entry("La date d'expiration est obligatoire", "Expiry date is required"),
            Map.entry("La date d'expiration doit être dans le futur", "Expiry date must be in the future"),
            Map.entry("La date et heure sont obligatoires", "Date and time are required"),
            Map.entry("La date du rendez-vous doit être dans le futur", "Appointment date must be in the future"),
            Map.entry("L'ID du médecin est obligatoire", "Doctor ID is required")
    );

    private static final class Rule {
        private final Pattern pattern;
        private final String replacement;

        private Rule(Pattern pattern, String replacement) {
            this.pattern = pattern;
            this.replacement = replacement;
        }
    }

    private static final List<Rule> RULES = List.of(
            new Rule(Pattern.compile("^Médecin introuvable: (.*)$"), "Doctor not found: $1"),
            new Rule(Pattern.compile("^Médecin introuvable avec l'ID: (.*)$"), "Doctor not found with ID: $1"),
            new Rule(Pattern.compile("^Patient introuvable avec l'ID: (.*)$"), "Patient not found with ID: $1"),
            new Rule(Pattern.compile("^Patient introuvable avec l'email: (.*)$"), "Patient not found with email: $1"),
            new Rule(Pattern.compile("^Patient introuvable: (.*)$"), "Patient not found: $1"),
            new Rule(Pattern.compile("^Dossier médical introuvable: (.*)$"), "Medical record not found: $1"),
            new Rule(Pattern.compile("^Rendez-vous introuvable: (.*)$"), "Appointment not found: $1"),
            new Rule(Pattern.compile("^Ordonnance introuvable: (.*)$"), "Prescription not found: $1"),
            new Rule(Pattern.compile("^Utilisateur introuvable: (.*)$"), "User not found: $1"),
            new Rule(Pattern.compile("^Ce rendez-vous ne peut pas être annulé \\(statut: (.*)\\)\\.$"), "This appointment cannot be cancelled (status: $1)."),
            new Rule(Pattern.compile("^Le créneau est hors des heures de travail du médecin \\((.*) - (.*)\\)\\.$"), "The time slot is outside the doctor's working hours ($1 - $2)."),
            new Rule(Pattern.compile("^Accès refusé: (.*)$"), "Access denied.")
    );

    private MessageTranslator() { }

    /** Vrai si l'en-tête Accept-Language demande l'anglais. */
    public static boolean isEnglish(String acceptLanguage) {
        return acceptLanguage != null && acceptLanguage.trim().toLowerCase().startsWith("en");
    }

    public static String translate(String message) {
        if (message == null || message.isEmpty()) {
            return message;
        }
        String exact = EXACT.get(message);
        if (exact != null) {
            return exact;
        }
        for (Rule rule : RULES) {
            Matcher matcher = rule.pattern.matcher(message);
            if (matcher.matches()) {
                return matcher.replaceFirst(rule.replacement);
            }
        }
        return message;
    }
}
