# Zadanie rekrutacyjne - systemy SIMON

Repozytorium startowe do [zadania rekrutacyjnego](TASK.md): odbiór zdarzeń z centrali przez TCP, trwały zapis, potwierdzenia i REST API odczytu. Zadanie ma dwa warianty; wybierz jeden zgodnie z [TASK.md](TASK.md). Treść wybranego wariantu określa zakres oraz wymagane testy. Ścieżkę API, metodę i statusy projektujesz samodzielnie.

## Przygotowanie repozytorium i oddanie zadania

Publiczny szablon zawiera treść zadania, starter i symulator. **Twoje repozytorium, rozwiązanie oraz PR mają pozostać prywatne.** Nie używaj przycisku Fork i nie wysyłaj rozwiązania do publicznego szablonu.

1. Zaloguj się do GitHuba i otwórz [unity-t-group-poland/simon-recruitment-task](https://github.com/unity-t-group-poland/simon-recruitment-task).
2. Wybierz **Use this template > Create a new repository**. Jako **Owner** wskaż swoje konto osobiste, nadaj repozytorium nazwę i wybierz **Private**. Pozostaw **Include all branches** wyłączone, aby skopiować tylko `main`. Utwórz repozytorium i sprawdź oznaczenie **Private** przed rozpoczęciem pracy.
3. Sklonuj **swoje nowe repozytorium**, korzystając z jego adresu w menu **Code**. W katalogu lokalnego klona wykonaj `git switch main`, a następnie `git switch -c solution`. Pracuj na `solution`; `main` pozostaw niezmienione jako punkt startowy do porównania.
4. Wybierz wariant zadania ([TASK.md](TASK.md)). Uruchom starter zgodnie z [sekcją "Szybki start"](#szybki-start), zaimplementuj wybrany wariant i wykonaj wymagane w nim testy. Uzupełnij w README sekcję "Notatki do rozwiązania", w tym wybrany wariant, wyniki testów, uzasadnienia, ograniczenia, źródła i faktyczny czas pracy. Zacommituj zmiany na `solution`.
5. Wypchnij gałąź do własnego repozytorium: `git push -u origin solution`.
6. **We własnym prywatnym repozytorium** wybierz **Pull requests > New pull request**, ustaw **base: main** oraz **compare: solution**. Podaj wybrany wariant w tytule PR, uzupełnij formularz i otwórz PR. PR porównuje dwie gałęzie w Twoim repozytorium, nie Twoją kopię z `unity-t-group-poland/simon-recruitment-task`.
7. W swoim repozytorium otwórz **Settings > Collaborators > Add people**, wyszukaj użytkownika [mikhailrasvodin](https://github.com/mikhailrasvodin) i wyślij mu zaproszenie. Nie wystarczy samo wpisanie loginu w opisie PR. Nie nadawaj dostępu do innych swoich repozytoriów.
8. Odpowiedz na wiadomość od rekrutera, przesyłając link do PR i informację, że zaproszenie zostało wysłane. Podaj imię i nazwisko, aby można było powiązać zgłoszenie z rekrutacją. Nie załączaj archiwum z kodem. Nie musisz czekać na akceptację zaproszenia, aby utworzyć PR i wysłać wiadomość; oceniający uzyska dostęp po jego przyjęciu.
9. Odpowiadaj na komentarze w tym samym PR. Poprawki commituj i wypychaj na `solution`; będą widoczne w istniejącym PR. Opisz, co poprawiłeś i jak to sprawdziłeś. Do zakończenia review nie scalaj PR, nie zmieniaj `main` i nie usuwaj repozytorium ani dostępu oceniającego.

Do rozpoczęcia pracy nie potrzebujesz zaproszenia do organizacji ani repozytorium przygotowanego przez rekrutera. Samodzielnie tworzysz prywatną kopię z szablonu.

Sprawy organizacyjne zgłaszaj w odpowiedzi na wiadomość od rekrutera. Pytania techniczne dotyczące zadania i rozwiązania umieszczaj w PR. Możesz otworzyć PR wcześniej, po wypchnięciu pierwszych zmian na `solution`; zaznacz wtedy w opisie wybrany wariant i to, że praca trwa, zaproś oceniającego i prześlij link z pytaniem. Przy oddaniu uzupełnij ten sam PR i zgłoś gotowość rozwiązania. Całe review odbywa się asynchronicznie, bez prezentacji ani spotkania z omówieniem kodu.

## Zawartość startera

Szablon zawiera uruchamialną aplikację, konfigurację PostgreSQL i jOOQ, inicjalizację schematu, Maven Wrapper, test połączenia z bazą, symulator centrali i GitHub Actions. Klient TCP, parser, model, właściwy schemat danych, API odczytu i testy reguł zadania są do przygotowania. Poprawny wynik testu startowego nie oznacza rozwiązania zadania.

- **Schemat bazy:** `src/main/resources/db/schema.sql` jest wykonywany przy każdym starcie aplikacji i testów (`spring.sql.init.mode=always`). Zawiera przykładową tabelę do zastąpienia własnym schematem. Skrypt musi dać się wykonać wielokrotnie na tej samej bazie. Jeśli wolisz narzędzie migracji, podłącz je i opisz w notatkach.
- **Dostęp do danych:** starter ma zależność jOOQ; przy Spring Data JPA dodaj `spring-boot-starter-data-jpa`. `DatabaseConnectionIT` korzysta z `JdbcTemplate`, więc działa przy obu wyborach.
- **Przełącznik TCP:** właściwość `simon.tcp.enabled` (zmienna `SIMON_TCP_ENABLED`, domyślnie `true`) ma w profilu `test` wartość `false`. Użyj jej w swoim kliencie TCP, aby testy Springa nie łączyły się z centralą.
- **Symulator centrali:** `tools/panel_simulator.py` wymaga Python 3.9+ i wyłącznie biblioteki standardowej. Protokół wybierasz parametrem `--protocol`: `line` dla wariantu podstawowego, `sp1` dla wariantu rozszerzonego. Przykład: `python tools/panel_simulator.py --protocol line --scenario normal`. Lista scenariuszy i oczekiwany wynik są w treści wariantu: [podstawowy](TASK-podstawowy.md#symulator-i-testy), [rozszerzony](TASK-rozszerzony.md#symulator-i-testy).

Po zaimplementowaniu klienta uruchamiaj symulator w osobnym terminalu przed aplikacją. Wyniki `PASS`/`FAIL` symulatora dotyczą komunikacji TCP, nie zapisu ani API.

Zadanie wykonujesz w domu. Pytania o rozwiązanie, odpowiedzi i poprawki odbywają się wyłącznie asynchronicznie w PR na GitHubie; nie będzie prezentacji, spotkania z omówieniem zadania ani live codingu. **AI jest niedozwolone**, również podczas pisania dokumentacji, odpowiedzi i poprawek w PR. Dozwolone są dokumentacja, wyszukiwanie źródeł i zwykłe funkcje IDE. Szczegółowe zasady są w sekcji "Zakres i organizacja" wybranego wariantu.

## Wymagania

- **JDK 8**, wskazany przez `JAVA_HOME`. Maven Enforcer sprawdza rzeczywisty JDK, nie tylko poziom składni. `./mvnw -v` pokazuje używaną Javę.
- **Docker z Compose v2** albo własny PostgreSQL 16. Docker jest wygodnym sposobem uruchomienia baz, nie wymaganiem implementacji aplikacji.
- Internet przy pierwszym pobraniu Maven i zależności. Projekt korzysta z publicznego Maven Central.
- **Python 3.9+** do uruchomienia dostarczonego symulatora centrali.

Wersje startowe: Spring Boot 2.7.18, jOOQ 3.12.3, PostgreSQL JDBC 42.7.4, Maven 3.9.9, Maven Wrapper 3.3.2. Są dobrane do ćwiczenia zgodności z Java 8. `pom.xml` jest źródłem wersji bibliotek.

## Szybki start

Uruchom bazę aplikacji:

```bash
docker compose up -d --wait postgres
```

Linux/macOS:

```bash
./mvnw spring-boot:run
```

Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Po zaimplementowaniu klienta TCP uruchamiaj najpierw symulator, a potem aplikację. Aplikacja uruchomiona przed centralą nie podejmie odbioru; uruchom ją wtedy ponownie. Do sprawdzenia samej infrastruktury bez centrali ustaw `SIMON_TCP_ENABLED=false`.

Stan infrastruktury: [http://127.0.0.1:8080/actuator/health](http://127.0.0.1:8080/actuator/health). Początkowo powinien zwrócić `{"status":"UP"}`. API zadania nie jest jeszcze zaimplementowane.

Lokalne dane połączenia:

| Baza | Port hosta | Nazwa | Użytkownik | Hasło tylko do lokalnego ćwiczenia |
| --- | ---: | --- | --- | --- |
| Aplikacja | 54329 | simon_recruitment | recruitment | local-recruitment-only |
| Testy | 54330 | simon_recruitment_test | recruitment_test | local-test-only |

Bazy i HTTP aplikacji domyślnie nasłuchują na `127.0.0.1`. Dane aplikacji mają osobny wolumen. Baza testowa korzysta z pamięci tymczasowej i traci dane po zatrzymaniu kontenera; testy powinny dodatkowo izolować dane między scenariuszami.

## Testowanie

Uruchom oddzielną bazę testową, a następnie pełną weryfikację:

```bash
docker compose --profile test up -d --wait postgres-test
./mvnw clean verify
```

W PowerShell drugie polecenie ma postać `./mvnw.cmd clean verify`.

- `*Test` / `*Tests`: testy uruchamiane przez Surefire w fazie `test`.
- `*IT`: testy integracyjne uruchamiane przez Failsafe w `verify`; dołącz `@ActiveProfiles("test")` do testów korzystających z konfiguracji testowej.
- Samo `./mvnw test` nie wykonuje `*IT`. W początkowym szablonie jest jeden test integracyjny połączenia, bez testów jednostkowych.
- Raporty: `target/surefire-reports` i `target/failsafe-reports`.

Schemat z `src/main/resources/db/schema.sql` jest tworzony przy starcie kontekstu Springa, również w testach i w GitHub Actions. Testy nie powinny zależeć od danych pozostawionych przez inne testy.

GitHub Actions jest skonfigurowane dla PR do `main`, push do `main` i uruchomienia ręcznego. Workflow działa w Twoim repozytorium; jego dostępność zależy od ustawień repozytorium i limitów Twojego konta. Jeśli nie uruchomi się w PR, sprawdź kartę Actions oraz ustawienia repozytorium. Niezależnie od wyniku CI wykonaj testy lokalnie i zapisz ich wynik w README.

Testy samego symulatora uruchomisz osobno, bez bazy i aplikacji:

```bash
python -m unittest discover -s tools -p test_panel_simulator.py -v
```

GitHub Actions wykonuje również te testy. Nie zastępują one wymaganych testów Twojego rozwiązania uruchamianych przez Maven.

## Własna konfiguracja

| Zmienna | Zastosowanie |
| --- | --- |
| `DB_URL`, `DB_USER`, `DB_PASSWORD` | Połączenie aplikacji |
| `TEST_DB_URL`, `TEST_DB_USER`, `TEST_DB_PASSWORD` | Połączenie testów z profilem `test` |
| `SERVER_PORT`, `SERVER_ADDRESS` | Port/adres HTTP aplikacji |
| `SIMON_TCP_ENABLED` | Włączenie klienta TCP (`simon.tcp.enabled`), domyślnie `true` |
| `DB_PORT`, `TEST_DB_PORT` | Opcjonalna zmiana portów hosta w Compose |

Przy zmianie `DB_PORT` ustaw też `DB_URL`; analogicznie dla bazy testowej. Przykład zmiany portu testowego w PowerShell:

```powershell
$env:TEST_DB_PORT = '54331'
$env:TEST_DB_URL = 'jdbc:postgresql://127.0.0.1:54331/simon_recruitment_test'
docker compose --profile test up -d --wait postgres-test
.\mvnw.cmd clean verify
```

## Pakowanie i zakończenie pracy

Po `clean verify` uruchamialny JAR znajduje się w `target`:

```bash
java -jar target/simon-recruitment-0.1.0-SNAPSHOT.jar
```

Do działania wymaga uruchomionej bazy aplikacji. Zatrzymanie kontenerów:

```bash
docker compose --profile test down
```

To zachowuje wolumen danych aplikacji; baza testowa jest tymczasowa. W razie potrzeby zmiany konfiguracji wystarczą lokalne zmienne środowiskowe.

## Notatki do rozwiązania - uzupełnij

- Wybrany wariant (podstawowy / rozszerzony):
- Dostęp do danych (jOOQ / Spring Data JPA) i krótkie uzasadnienie:
- Zaimplementowane zachowanie:
- Schemat i jego inicjalizacja:
- Reguły tożsamości, indeksy i uzasadnienie:
- Konfiguracja połączenia z centralą i sposób wznowienia odbioru po rozłączeniu:
- Uruchomione testy i wynik:
- Ograniczenia lub niedokończone elementy:
- Czas pierwszej implementacji:
- Czas poprawek po review:
- Wykorzystane źródła i narzędzia:

Odpowiedzi na pytania z wybranego wariantu (sekcja o konfiguracji w treści wariantu):

1.
2.
3.
