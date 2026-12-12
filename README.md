# aeroCalc

Site de calculateurs aéronautiques pour pilotes privés et professionnels.

## Calculateurs

- Altitude densité (pression + température)
- Pression et température ISA selon l'altitude
- Vent de face / arrière et vent traversier
- Endurance : temps et distance restants
- Portée théorique VOR
- Temps avant le Top of Descent (TOD)

## Technique

- Java 21, Jakarta Servlet 6 (Jakarta EE 10), JSP, CSS moderne sans framework
- Maven : `mvn test` pour les tests, `mvn package` pour le WAR
- Déploiement sur un serveur compatible Jakarta EE 10 (ex. Tomcat 10.1+)

> Outil d'aide au calcul : toujours vérifier avec la documentation officielle de l'avion et les données météo du jour.
