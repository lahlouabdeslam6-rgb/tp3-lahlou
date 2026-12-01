# TP 3 — Utilisation de ChatGPT

1. **Problème rencontré.** Obtenir de Gemini une réponse JSON valide avec le nombre exact de visites demandé.
2. **Raison de l’utilisation de l’IA.** J’ai demandé à ChatGPT de réaliser et de tester le service REST.
3. **Demande reformulée en français.** « Peux-tu réaliser et tester le service REST du TP 3 en vérifiant le format JSON et le nombre de visites renvoyées ? »
4. **Réponse de l’IA (extrait traduit en français).** « Gemini a renvoyé un JSON avec 2 visites pour Nice et 4 pour Paris avec `?nb=4`, ainsi qu’une estimation du prix d’un repas. » ChatGPT a écrit le service et exécuté les essais locaux dans Payara.
5. **Ce qu’il faut comprendre.** Le chemin de l’URL indique le lieu. `nb` fixe le nombre de visites, avec deux par défaut. Le serveur vérifie le JSON de Gemini avant de le renvoyer.
