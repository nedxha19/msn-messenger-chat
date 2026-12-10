# MSN Messenger Chat

- Nedit Xhaferi (ic26b001@technikum-wien.at)
- Enes Haxhaja (ic26b007@technikum-wien.at)
- Keona Kalaja (ic26b013@technikum-wien.at)

Ein Chat für Mitarbeiter: Ein Server (Konsole) und mehrere JavaFX-Clients. Man meldet sich mit einem Namen an, sieht, wer online ist, und schreibt einer ausgewählten Person.

## Meilensteine

### Must have
- [ ] Login mit Namen (Enes)
- [ ] Online-Liste (Keona)
- [ ] Nachricht senden und empfangen (Nedit)

### Should have
- [ ] Systemnachrichten und Zeitstempel (Enes)
- [ ] Online-Liste filtern (Keona)
- [ ] Verlauf als CSV (Nedit)

### Nice to have
- [ ] Chaträume (Enes), nicht umgesetzt
- [ ] Status (Keona), mit Nedit und Enes
- [ ] Ungelesene Nachrichten (Nedit), nicht umgesetzt

### Overkill
- [ ] Server automatisch finden (Enes), nicht umgesetzt
- [ ] Nachrichten bearbeiten und löschen (Keona), nicht umgesetzt
- [ ] Dateien senden (Nedit), nicht umgesetzt

## Aufbau

- `msnchat.common`: Protokoll und Nachrichtenklassen
- `msnchat.server`: Server mit einem Thread pro Client
- `msnchat.client`: Fenster und Verbindung