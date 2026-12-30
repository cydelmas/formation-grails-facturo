-- =====================================================================
-- Facturo - calculs des commandes d'achat (exercice 4)
-- =====================================================================

SET NAMES utf8mb4;

DELIMITER //

CREATE OR REPLACE FUNCTION f_montant_achat_ht(p_qte INT, p_prix DECIMAL(12,2))
  RETURNS DECIMAL(12,2)
  DETERMINISTIC
  RETURN ROUND(p_qte * p_prix, 2) //

CREATE OR REPLACE FUNCTION f_montant_achat_ttc(p_qte INT, p_prix DECIMAL(12,2), p_tva DECIMAL(5,2))
  RETURNS DECIMAL(12,2)
  DETERMINISTIC
  RETURN ROUND(f_montant_achat_ht(p_qte, p_prix) * (1 + COALESCE(p_tva, 0) / 100), 2) //

CREATE OR REPLACE VIEW v_commande_totaux AS
SELECT c.id AS commande_id,
       c.numero,
       c.statut,
       c.date_commande,
       c.date_livraison_prevue,
       c.date_reception,
       f.id AS fournisseur_id,
       f.raison_sociale,
       COUNT(l.id) AS nb_lignes,
       COALESCE(SUM(f_montant_achat_ht(l.quantite, l.prix_achat_ht)), 0.00) AS total_ht,
       COALESCE(SUM(f_montant_achat_ttc(l.quantite, l.prix_achat_ht, p.taux_tva)), 0.00) AS total_ttc,
       COALESCE(SUM(f_montant_achat_ttc(l.quantite, l.prix_achat_ht, p.taux_tva)), 0.00)
         - COALESCE(SUM(f_montant_achat_ht(l.quantite, l.prix_achat_ht)), 0.00) AS total_tva,
       CASE WHEN c.statut = 'ENVOYEE'
                  AND c.date_livraison_prevue IS NOT NULL
                  AND c.date_livraison_prevue < CURDATE()
            THEN TRUE ELSE FALSE END AS en_retard
  FROM commande_achat c
  JOIN fournisseur f ON f.id = c.fournisseur_id
  LEFT JOIN ligne_commande_achat l ON l.commande_achat_id = c.id
  LEFT JOIN produit p ON p.id = l.produit_id
 GROUP BY c.id, c.numero, c.statut, c.date_commande, c.date_livraison_prevue,
          c.date_reception, f.id, f.raison_sociale //

DELIMITER ;
