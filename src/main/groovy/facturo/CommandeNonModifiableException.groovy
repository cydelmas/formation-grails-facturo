package facturo

class CommandeNonModifiableException extends RuntimeException {
    CommandeNonModifiableException(Long commandeId) {
        super("La commande ${commandeId} n'est plus modifiable")
    }
}
