package com.example.demo.budgetline.entity;

/*
============================================================
IMPORT DES ANNOTATIONS JPA
============================================================
Ces annotations viennent de spring-boot-starter-data-jpa.
Elles permettent de transformer une classe Java en table SQL.
============================================================
*/

import java.time.LocalDateTime; // Toutes les annotations JPA

import jakarta.persistence.Column; // Pour la date/heure
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*
============================================================
@Entity - DÉCLARE QUE C'EST UNE TABLE
============================================================
@Entity : Dit à JPA : "Cette classe représente une table"
@Table(name = "budget_line") : Définit le nom de la table.
Si on ne met pas @Table, le nom de la table serait "budget_line" 
(le nom de la classe en minuscule).
============================================================
*/

@Entity
@Table(name = "budget_line")
public class BudgetLine {

    /*
    ============================================================
    @Id - LA CLÉ PRIMAIRE
    ============================================================
    @Id : Marque la clé primaire (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) :
    - IDENTITY = AUTO_INCREMENT en SQL
    - La base de données génère automatiquement l'ID
    - Chaque nouvelle ligne aura un ID unique qui s'incrémente
    ============================================================
    */

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /*
    ============================================================
    @Column - CONFIGURATION DES COLONNES
    ============================================================
    @Column : Configure la colonne dans la table
    nullable = false : La colonne ne peut pas être NULL
    length = 50 : Taille maximale (pour VARCHAR)
    name = "allocated_amount" : Nom dans la base de données
    ============================================================
    */

    // CODE DE LA LIGNE BUDGÉTAIRE (ex: "BUDGET-2026-001")
    @Column(nullable = false, length = 50)
    private String code;

    // INTITULÉ DE LA DÉPENSE (ex: "Achat matériel informatique")
    @Column(nullable = false, length = 255)
    private String label;

    // MONTANT ALLOUÉ (ex: 10000.00)
    @Column(name = "allocated_amount", nullable = false)
    private Double allocatedAmount;

    // MONTANT DÉJÀ DÉPENSÉ (ex: 3500.00)
    @Column(name = "spent_amount", nullable = false)
    private Double spentAmount;

    // MONTANT RESTANT (calculé automatiquement)
    @Column(name = "remaining_amount")
    private Double remainingAmount;

    // STATUT : "OPEN" (ouvert) ou "CLOSED" (fermé)
    @Column(nullable = false, length = 20)
    private String status;

    // DATE DE CRÉATION (date/heure de création de la ligne)
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    /*
    ============================================================
    CONSTRUCTEURS
    ============================================================
    */
    
    // Constructeur vide (OBLIGATOIRE pour JPA)
    // JPA en a besoin pour créer des objets à partir de la base
    public BudgetLine() {}

    /*
    ============================================================
    CONSTRUCTEUR AVEC PARAMÈTRES
    ============================================================
    Initialise une nouvelle ligne budgétaire avec des valeurs par défaut:
    - spentAmount = 0.0 (rien n'a été dépensé)
    - remainingAmount = allocatedAmount (tout est disponible)
    - status = "OPEN" (ouverte)
    - createdAt = date/heure actuelle
    ============================================================
    */
    public BudgetLine(String code, String label, Double allocatedAmount) {
        this.code = code;
        this.label = label;
        this.allocatedAmount = allocatedAmount;
        this.spentAmount = 0.0; // Au départ, rien n'est dépensé
        this.remainingAmount = allocatedAmount; // Tout est disponible
        this.status = "OPEN"; // La ligne est ouverte
        this.createdAt = LocalDateTime.now(); // Date actuelle
    }

    /*
    ============================================================
    GETTERS ET SETTERS
    ============================================================
    Getters : récupérer la valeur d'un champ
    Setters : modifier la valeur d'un champ
    
    JPA utilise les getters/setters pour accéder aux données.
    C'est OBLIGATOIRE d'avoir des getters et setters pour JPA.
    ============================================================
    */
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public Double getAllocatedAmount() { return allocatedAmount; }
    
    /*
    ============================================================
    SETTER SPÉCIAL POUR allocatedAmount
    ============================================================
    Quand on modifie le montant alloué, on recalcule 
    automatiquement le montant restant.
    ============================================================
    */
    public void setAllocatedAmount(Double allocatedAmount) { 
        this.allocatedAmount = allocatedAmount;
        calculateRemaining(); // Recalcul automatique
    }

    public Double getSpentAmount() { return spentAmount; }
    
    /*
    ============================================================
    SETTER SPÉCIAL POUR spentAmount
    ============================================================
    Quand on modifie le montant dépensé, on recalcule 
    automatiquement le montant restant.
    ============================================================
    */
    public void setSpentAmount(Double spentAmount) { 
        this.spentAmount = spentAmount;
        calculateRemaining(); // Recalcul automatique
    }

    public Double getRemainingAmount() { return remainingAmount; }
    public void setRemainingAmount(Double remainingAmount) { 
        this.remainingAmount = remainingAmount; 
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    /*
    ============================================================
    MÉTHODE CALCULER LE MONTANT RESTANT
    ============================================================
    Cette méthode est automatiquement appelée chaque fois que 
    le montant alloué ou le montant dépensé est modifié.
    
    Règle métier:
    - remainingAmount = allocatedAmount - spentAmount
    - Si remainingAmount <= 0, le status devient automatiquement "CLOSED"
    ============================================================
    */
    private void calculateRemaining() {
        // Vérifie que les deux valeurs existent
        if (this.allocatedAmount != null && this.spentAmount != null) {
            // Calcul du montant restant
            this.remainingAmount = this.allocatedAmount - this.spentAmount;
            
            // Si le montant restant est zéro ou négatif, on ferme la ligne
            if (this.remainingAmount <= 0) {
                this.status = "CLOSED";
            }
        }
    }
}