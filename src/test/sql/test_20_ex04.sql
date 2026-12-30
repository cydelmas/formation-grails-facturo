-- Tests SQL des calculs d'achat (exercice 4).
SET NAMES utf8mb4;
DROP PROCEDURE IF EXISTS assert_egal;
DELIMITER //
CREATE PROCEDURE assert_egal(IN p_nom VARCHAR(100), IN p_obtenu VARCHAR(200), IN p_attendu VARCHAR(200))
BEGIN
  IF NOT (p_obtenu <=> p_attendu) THEN
    SET @msg = LEFT(CONCAT(p_nom, ' : obtenu ', COALESCE(p_obtenu, 'NULL'), ', attendu ', COALESCE(p_attendu, 'NULL')), 128);
    SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = @msg;
  END IF;
END //
DELIMITER ;

START TRANSACTION;
CALL assert_egal('achat HT', f_montant_achat_ht(5, 12.90), '64.50');
CALL assert_egal('achat TTC TVA 5,5', f_montant_achat_ttc(1, 29.00, 5.5), '30.60');
CALL assert_egal('commande 2 HT', (SELECT total_ht FROM v_commande_totaux WHERE commande_id = 2), '680.00');
INSERT INTO commande_achat (fournisseur_id, date_commande, statut) VALUES (1, CURDATE(), 'BROUILLON');
SET @commande_vide = LAST_INSERT_ID();
CALL assert_egal('commande sans ligne',
  (SELECT total_ht FROM v_commande_totaux WHERE commande_id = @commande_vide), '0.00');
INSERT INTO commande_achat (fournisseur_id, date_commande, statut) VALUES (3, CURDATE(), 'BROUILLON');
SET @commande_tva = LAST_INSERT_ID();
INSERT INTO ligne_commande_achat (commande_achat_id, produit_id, quantite, prix_achat_ht)
  VALUES (@commande_tva, 7, 1, 29.00);
CALL assert_egal('commande avec TVA 5,5',
  (SELECT total_ttc FROM v_commande_totaux WHERE commande_id = @commande_tva), '30.60');
CALL assert_egal('vue fournisseur',
  (SELECT fournisseur_id FROM v_commande_totaux WHERE commande_id = 3), '3');

ROLLBACK;
DROP PROCEDURE IF EXISTS assert_egal;
SELECT 'test_20_ex04 : OK' AS resultat;
