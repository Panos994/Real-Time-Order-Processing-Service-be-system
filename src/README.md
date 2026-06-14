\# Real-Time Order Processing Service



Αυτό το project είναι μια υπηρεσία επεξεργασίας παραγγελιών σε πραγματικό χρόνο, υλοποιημένη με τεχνολογίες Spring Boot, Java, PostgreSQL και Docker. Υποστηρίζει idempotency για την αποφυγή διπλών παραγγελιών.



\## Τεχνολογίες



\- Java 17+

\- Spring Boot

\- PostgreSQL

\- Docker \& Docker Compose



\## Περιγραφή



Η υπηρεσία δέχεται παραγγελίες σε πραγματικό χρόνο και τις επεξεργάζεται με ασφάλεια, εξασφαλίζοντας ότι κάθε παραγγελία εκτελείται μόνο μία φορά (idempotency). Η αποθήκευση γίνεται σε PostgreSQL βάση δεδομένων.



\## Χαρακτηριστικά



\- Real-time order processing

\- Idempotency key για αποφυγή διπλών παραγγελιών

\- REST API για υποβολή παραγγελιών

\- Dockerized εφαρμογή για εύκολη ανάπτυξη και δοκιμή



\## Εκκίνηση με Docker (check application properties)



1\. Εκκινήστε την βάση δεδομένων PostgreSQL:



\----
API

Υποβολή παραγγελίας

POST /orders



Παράδειγμα σώματος αιτήματος:



json

{

&#x20; "orderId": "12345",

&#x20; "customerId": "67890",

&#x20; "items": \[

&#x20;   {

&#x20;     "productId": "abc",

&#x20;     "quantity": 2

&#x20;   }

&#x20; ],

&#x20; "idempotencyKey": "unique-key-123"

}

Το

idempotencyKey

εξασφαλίζει ότι η ίδια παραγγελία δεν θα επεξεργαστεί ξανά.

