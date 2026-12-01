Java-Blockpuzzle
Ein Desktop-Spiel mit Java Swing und Java2D. Du bewegst und drehst fallende Spielsteine, um waagerechte Reihen zu füllen. Vollständige Reihen verschwinden, die Blöcke darüber rücken nach und du bekommst Punkte. Die Seitenanzeige zeigt den nächsten Stein, das Level und den Punktestand.
Start
Du brauchst ein JDK (empfohlen Java 21) und eine grafische Desktop-Umgebung. Führe die Befehle im Projektordner aus. Das Projekt verwendet ausschließlich die Java-Standardbibliothek.

</> Bash
javac -encoding UTF-8 -d out -sourcepath src src/main/Main.java
java -cp out main.Main

Steuerung 

| Taste | Aktion |
| --- | --- |
| W | Spielstein drehen |
| A | Nach links bewegen |
| S | Einen Schritt nach unten bewegen |
| D | Nach rechts bewegen |
| Leertaste | Pause ein- oder ausschalten |

Wenn der Platz am Startpunkt blockiert ist und der neue Stein nicht weiterfallen kann, endet das Spiel. Um neu zu starten, schließe das Fenster und führe den Startbefehl erneut aus.

Projektaufbau

| Datei oder Paket | Aufgabe |
| --- | --- |
| `src/main/Main.java` | Öffnet das Spielfenster. |
| `src/main/GamePanel.java` | Aktualisiert und zeichnet das Spiel mit einem Swing-Timer. |
| `src/main/KeyHandeler.java` | Erfasst Tastatureingaben. |
| `src/main/PlayManager.java` | Verwaltet das Spielfeld, die Steinfolge, das Entfernen von Reihen und die Punktwertung. |
| `src/mino/` | Enthält Block, Steinformen, Drehung und Kollisionsprüfung. |
