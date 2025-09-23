# Processing App

## Setup

Um die processing Library verwenden zu können, muss sie mit folgendem Befehl installiert werden.

```bash
mvn install:install-file -Dfile="src/main/resources/lib/core-4.4.7.jar" -DgroupId=org.processing -DartifactId=core -Dversion=4.4.7 -Dpackaging=jar -DgeneratePom=true
```

Starte die Demoapplikation indem du die Klasse `ProcessingApp` ausführst. Melde dich bei Problemen bei deine:r Lernbegleiter:in.

## Einstiegsübungen QlockTwo

Ändere den Code so ab, dass die QlockTwo App gestartet wird. Mach dich mit dem Code darin vertraut.

### Minutenanzeige

Ändere den Code im Package `qlocktwo` so ab, dass die Uhr auch Minuten anzeigen kann.

1. Falls die Minute durch 5 teilbar ist, ändert sich nichts.
2. Eine Minute später erscheint ein Punkt oben links.
3. Zwei Minuten später erscheint ein weiterer Punkt oben rechts.
4. Drei Minuten später erscheint ein weiterer Punkt unten links.
5. Vier Minuten später erscheint ein weiterer Punkt unten rechts.

### Weitere Sprache

Erweitere die Uhr um eine weitere Sprache deiner Wahl. mit der Taste `L` soll zwischen den beiden Sprachen gewechselt werden können.

## Processing Projekt

Überlege dir ein kleines Projekt, welches du während den Ferien mit Processing umsetzen möchtest. Berücksichtige die Anzahl deiner Anwesenheitstage.
Mögliche Projektideen:

- Snake
- Viergewinnt
- Ein Jump and Run Spiel
- Space Invaders
- Deine eigene Idee. Sprich dich mit der betreuenden Person ab.
