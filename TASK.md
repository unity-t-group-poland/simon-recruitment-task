# Zadanie rekrutacyjne - systemy SIMON

Zadanie ma dwa warianty. Wybierz jeden i zrealizuj go w całości. Oba dotyczą tej samej domeny: aplikacja odbiera przez TCP zdarzenia z fikcyjnej centrali alarmowej, zapisuje je w PostgreSQL, potwierdza odbiór i udostępnia odczyt przez REST.

| Wariant | Protokół | Treść |
| --- | --- | --- |
| Podstawowy | linie tekstu zakończone LF | [TASK-podstawowy.md](TASK-podstawowy.md) |
| Rozszerzony | binarne ramki SP/1 z sumą kontrolną, równoległe zapisy | [TASK-rozszerzony.md](TASK-rozszerzony.md) |

Wariant rozszerzony obejmuje więcej zagadnień protokołu i spójności danych. Wybór wariantu wpływa na stanowisko, które ostatecznie zaproponujemy. Oceniamy poprawność i jakość rozwiązania w wybranym wariancie, nie liczbę zrobionych wariantów. Nie łącz wariantów i nie realizuj obu.

Wybrany wariant podaj w tytule i opisie PR. Starter, symulator (`tools/panel_simulator.py`) i proces oddania w [README](README.md) są wspólne.
