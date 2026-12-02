# Project Gym 

## Vad gör programmet?
Programmet hanterar olika medlemskap, visar vad som ingår i dem och kontrollerar att antal pass inte kan bli negativt. Varje medlemskap har sin egna medlem med namn.
De kommer finnas 3 medlemskapstyper bas premium och senare student.
Superklassen kommer ha en räknare som håller koll på antalet medlemmar med static.
Trana kommmer vara en metod som körs med for-loop.

## Hur kommer programmet fungera?
Main skapar olika medlemskap (Bas,Premium och Student) som objekt.
sedan skickas dom till en gemensam metod som tar emot superklassen Mdelemskap. Metoden anropar den abstrakta metoden utan att kolla vilken typ objektet är. Java väljer automatiskt subklassen egen version (override)
Fälten i Medlemskap är private och ska ha getters så att andra klasser kan läsa samt anropa med getters. Antalet kommer ökas när en ny objekt skapas i main.
For loopen kommer se till att varje gång en person tränar så kommer det dras av på antalPass.

## Gemensamt och skillnader
### Gemensamt
**Fält**
Alla medlemskap har ett namn (`namn`), och ett antal antal träningspass (`antalPass`)
**Konstruktor** 
Alla subklasser använder superklassen konstruktor via `super()`, vilket samtidigt ökar `static` räknaren
**Metoder**
Alla medlemskap använder samma getters och samma regel i `setAntalPass()` som stoppar negativa värden.
Alla subklasser är tvingade att använda/implementera den abstrakta metoden `visa` 

### Skillnader
Alla tre klasser har sin egna version av visa som skriver ut de unika medlemskapet.
Detta med hjälp av Override.

## Klassstruktur

**Superklass**
Superklass kommer vara Medlemskap, en abstract klass som kommer 
att fungera som en mall för vad subklasserna ska innehålla.

**Subklass**
Projektet kommer innehålla 2-3 subklasser som kommer ärva konstruktor och metoder från superklassen.
Bas, premium och student.

## .gitignore
-## .gitignore
.idea/ *.iml 
out/
Dessa filer ska inte med. Out kommer skapas när du kör programmet för första gången.
Har med den i out redan nu, filerna som kommer ligga i den mappen är kompilerade filer.
När man kör koden så kompileras koden av Javac i JDK från källkod till bytecode (det är här .class filerna skapas).
Sedan översätter JVM (Java virtual Machine) .class filerna från nytecode till maskinkod.


## Kodförklaring/kodförståelse//Nedbrytning
**Vanlig Class vs Abstract class**
Man använder abstract class när man endast vill ha det som en mall
som subklasserna utgår från. Tillexempel är både Bas och Premium 
samma sak som en Medlemskap darför skapar man Medlemskap med en konstruktor
i konstruktor finns gemensamma egenskaper (variablar) som både Bas och Premium sedan ärver.
Dessutom så skapar man abstrakta metoder som sätter krav på att subklassernna ska ha en
egen variant utav. Mycket av detta hade man kunnat göra med en vanlig klass också men abtract class låter dig inte skapa ny objekt från den, utan det går endast att skapa nya object från subklasserna.
Polymorfism = många former
I det här fallet betyder det att Medlemskap kan anta flera olika former, Bas, preimium osv.

## Inkapsling
**Privata fält**
Betyder att "annan kod inte har direkt tillgång till själva variabeln i minnet".
Men det går att ändra värdet dock endast på vissa sätt, tillexempel genom att byta värdet i objekten
eller att använda setters i klassen vilket är en metod att byta namn och dessa kan man erbjuda till andra klasser att anropa och sedan sedan lägga sitt egna värde.
Inkapsling betyder inte bara att man döljer datan utan det om att också ge dig mer kontroll att sätta upp regler bla med setters (villkor).
