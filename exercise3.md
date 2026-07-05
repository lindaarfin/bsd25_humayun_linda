# Jar 

Ein neue Klasse Graz erstellt. 
In **IntelliJ IDEA** habe ich mein Code geschrieben, damit ich Jar ausführen kann mit Bash.
Danach alles add und push. 
Bild erstellt mit ex3_1.png. 

Unit Test helfen dabei, Fehler im Code früherzeit zu erkennen.

## JUnit Tests für Calculator

### Ziel
Es sollen JUnit Tests erstellt werden, um die Funktionalität des Taschenrechners zu überprüfen. 

### Testfälle 

#### add(a,b)
-5 + 3 = 8 (positive Zahl)
-5 + 0 = 5 (Rangfall: Null)
-5 + 3 = -2 (negative Zahlen)

#### subract(a,b)
-5 - 3 = 2
-5 - 0 = 5
-3 - 5 = -8 (negatives Ergebnis)

#### multiply(a,b)
-5 * 3 = 15
-5 * 0 = 0 (Rangfall)
-5 * 3 = -15 (negative Zahl)

#### divide(a,b)
-15 / 3 = 5
5 / 2 = 2 (Ganzzahldivision)
-15 / 3 = -5 (negative Division)

###Zusammenfassung
Insgesammt wurde es 12 Testfälle pro Methode erstellt. 