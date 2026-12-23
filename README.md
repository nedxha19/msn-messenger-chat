# MSN Messenger Chat

- Nedit Xhaferi (ic26b001@technikum-wien.at)
- Enes Haxhaja (ic26b007@technikum-wien.at)
- Keona Kalaja (ic26b013@technikum-wien.at)

Ein Chat für Mitarbeiter: Ein Server (Konsole) und mehrere JavaFX-Clients. Man meldet sich mit einem Namen an, sieht, wer online ist, und schreibt einer ausgewählten Person.

## Meilensteine

### Must have
- [x] Login mit Namen (Enes)
- [x] Online-Liste (Keona)
- [x] Nachricht senden und empfangen (Nedit)

### Should have
- [x] Systemnachrichten und Zeitstempel (Enes)
- [x] Online-Liste filtern (Keona)
- [x] Verlauf als CSV (Nedit)

### Nice to have
- [ ] Chaträume (Enes), nicht umgesetzt
- [ ] Status (Keona), mit Nedit und Enes
- [ ] Ungelesene Nachrichten (Nedit), nicht umgesetzt

### Overkill
- [ ] Server automatisch finden (Enes), nicht umgesetzt
- [ ] Nachrichten bearbeiten und löschen (Keona), nicht umgesetzt
- [ ] Dateien senden (Nedit), nicht umgesetzt

## Server

Voraussetzung: JDK 21 oder neuer und Maven.

1. Die Klasse `msnchat.server.ChatServer` ausführen (in IntelliJ das grüne Dreieck neben `main`).
2. Im Run-Fenster steht `Server started at 4711`. Der Server wartet jetzt auf Clients an Port 4711.
3. Beenden mit dem roten Quadrat in IntelliJ.
4. Läuft schon ein Server auf Port 4711, steht `Server could not be started at 4711`.

## Client

1. Zuerst den Server starten.
2. Die Klasse `msnchat.client.Launcher` ausführen. Für mehrere Personen mehrfach starten (in IntelliJ: Run → Edit Configurations → **Modify options → Allow multiple instances**).
3. Einen Namen eingeben, im Feld **Server** steht `localhost`, auf **Anmelden** klicken.
4. Ist der Name schon vergeben, steht darunter eine Meldung. Ist der Server nicht gestartet, steht dort `Server nicht erreichbar`.

## Dateien

- `server.log`: Der Server schreibt Start, Login, Logout und Nachrichten hinein. Die Datei entsteht beim ersten Start im Projektordner.
- `history_NAME.csv`: Der Client speichert den Chatverlauf der Person NAME, eine Zeile pro Nachricht. Beim nächsten Login wird die Datei geladen.

## Protokoll

Der Client und der Server schicken sich Textzeilen. Die Teile einer Zeile sind mit `;` getrennt.

| Zeile | Richtung | Bedeutung |
|---|---|---|
| `LOGIN;Name` | Client an Server | anmelden |
| `LOGIN_OK` | Server an Client | Anmeldung angenommen |
| `LOGIN_FAILED;Text` | Server an Client | Anmeldung abgelehnt, Text nennt den Grund |
| `USERS;Name1;Name2` | Server an Client | alle, die online sind |
| `MSG;Empfänger;Text` | Client an Server | Nachricht senden |
| `MSG;Absender;Empfänger;Uhrzeit;Text` | Server an Client | Nachricht zustellen |
| `SYS;Uhrzeit;Text` | Server an Client | Systemnachricht |
| `STATUS;Status` | Client an Server | eigenen Status ändern |
| `STATUS;Name;Status` | Server an Client | Status einer Person |

## Aufbau

- `msnchat.common`: Protokoll und Nachrichtenklassen
- `msnchat.server`: Server mit einem Thread pro Client
- `msnchat.client`: Fenster und Verbindung

## Klassen

**msnchat.common** (für Server und Client)

- `Message`: abstrakte Oberklasse aller Nachrichten
- `TextMessage`: Nachricht von einer Person an eine andere
- `SystemMessage`: Nachricht des Systems, zum Beispiel "anna ist online"
- `Protocol`: Port, Befehlsnamen und das Zerlegen einer Zeile
- `ProtocolException`: Fehler bei einer ungültigen Zeile

**msnchat.server**

- `ChatServer`: nimmt Verbindungen an und verwaltet die angemeldeten Personen
- `ClientHandler`: ein Thread pro Client
- `ServerLog`: schreibt `server.log`
- `NameTakenException`: der Name ist schon vergeben

**msnchat.client**

- `Launcher`: Startklasse mit `main`
- `ChatApplication`: JavaFX-Anwendung, zeigt zuerst die Anmeldung, dann den Chat
- `LoginView`: Anmeldefenster
- `ChatView`: Chatfenster
- `ChatClient`: Verbindung zum Server
- `ChatHistory`: Verlauf als CSV-Datei
