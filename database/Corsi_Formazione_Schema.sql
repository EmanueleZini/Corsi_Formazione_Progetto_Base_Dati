-- Creazione database 

create schema corsi_formazione;
use corsi_formazione;

CREATE TABLE AZIENDA_FRUITRICE (
    PARTITA_IVA CHAR(11) PRIMARY KEY, -- La Partita IVA ha 11 caratteri
    NUMERO_DIPENDENTI INT NOT NULL, -- Numero di dipendenti deve essere obbligatorio
    MISSION VARCHAR(255), -- Mission può essere lunga
    TIPO VARCHAR(50), -- Tipo azienda (pubblica o privata)
    NOME VARCHAR(100) NOT NULL, -- Nome obbligatorio
    SEDE_LEGALE VARCHAR(100) -- Sede legale azienda
);

CREATE TABLE AZIENDA_EROGATRICE (
    PARTITA_IVA CHAR(11) PRIMARY KEY, 
    NUMERO_DIPENDENTI INT NOT NULL,
    MISSION VARCHAR(255),
    TIPO VARCHAR(50),
    NOME VARCHAR(100) NOT NULL,
    SEDE_LEGALE VARCHAR(100),
    RICAVI_TOTALI DECIMAL(15,2) -- Ricavi totali (Corsi personalizzati e corsi a catalogo) in formato numerico con due decimali
);

CREATE TABLE CORSO (
    ID INT PRIMARY KEY, -- ID univoco che identifica il corso
    DESCRIZIONE VARCHAR(255), -- Descrizione del corso
    DURATA INT NOT NULL, -- Durata obbligatoria in ore 
    TIPO VARCHAR(50) NOT NULL, -- Tipo di corso ( lezioni, laboratori o seminari)
    MODALITA VARCHAR(50) NOT NULL, -- Modalità del corso (online, in presenza, ecc.)
    TITOLO VARCHAR(100) NOT NULL -- Titolo del corso
);

CREATE TABLE CORSO_PERSONALIZZATO (
    ID_CORSO INT,  -- ID del corso, che fa riferimento alla tabella Corso
    DATA_INIZIO DATE,
    DATA_FINE DATE,
    COSTO INT,
    TEST_DMA CHAR(1),  -- T/F per il test DMA
    TRASFERTI INT,
    PARTITA_IVA_FRUITRICE CHAR(11),  -- Partita IVA dell'Azienda Fruitrice
    PRIMARY KEY (ID_CORSO),  -- La chiave primaria è ID_CORSO
    CONSTRAINT FK_CORSO_PERSONALIZZATO FOREIGN KEY (ID_CORSO) REFERENCES CORSO(ID),
    CONSTRAINT FK_AZIENDA_FRUITRICE FOREIGN KEY (PARTITA_IVA_FRUITRICE) REFERENCES AZIENDA_FRUITRICE(PARTITA_IVA)
);


CREATE TABLE CORSO_A_CATALOGO (
    ID INT PRIMARY KEY, -- ID del corso a catalogo, ereditato dalla tabella Corso
    SETTORE VARCHAR(100), -- Settore del corso
    COSTO DECIMAL(10, 2) NOT NULL, -- Costo del corso con formato decimale
    ARGOMENTI VARCHAR(255), -- Argomenti trattati nel corso
    CONSTRAINT FK_CORSO_A_CATALOGO FOREIGN KEY (ID) REFERENCES CORSO(ID) ON DELETE CASCADE -- Relazione con la tabella Corso
);


-- Classe (Entità Debole, si appoggia all'ID del Corso)
CREATE TABLE CLASSE (
    ID_CORSO INT,  -- ID del corso, che fa riferimento alla tabella Corso
    DATA_INIZIO DATE,
    DATA_FINE DATE,
    DATA_SCADENZA DATE,
    PARTITA_IVA_EROGATRICE CHAR(11),  -- La Partita IVA dell'Azienda Erogatrice
    PRIMARY KEY (ID_CORSO, DATA_INIZIO),  -- La chiave primaria è composta da ID_CORSO e DATA_INIZIO
    CONSTRAINT FK_CLASSE_CORSO FOREIGN KEY (ID_CORSO) REFERENCES CORSO(ID),
    CONSTRAINT FK_CLASSE_AZIENDA_EROGATRICE FOREIGN KEY (PARTITA_IVA_EROGATRICE) REFERENCES AZIENDA_EROGATRICE(PARTITA_IVA)
);

-- Iscrizione (Molti a Molti tra Azienda Fruitrice e Classe)
CREATE TABLE ISCRIZIONE (
    PARTITA_IVA CHAR(11), -- Chiave primaria di Azienda Fruitrice
    ID_CORSO INT, -- ID del corso
    DATA_INIZIO DATE, -- Data di inizio della classe
    DIPENDENTI INT, -- Numero di dipendenti iscritti alla classe
    CONSTRAINT PK_ISCRIZIONE PRIMARY KEY (PARTITA_IVA, ID_CORSO, DATA_INIZIO), -- Combinazione unica
    CONSTRAINT FK_ISCRIZIONE_AZIENDA FOREIGN KEY (PARTITA_IVA) REFERENCES AZIENDA_FRUITRICE(PARTITA_IVA) ON DELETE CASCADE,
    CONSTRAINT FK_ISCRIZIONE_CLASSE FOREIGN KEY (ID_CORSO, DATA_INIZIO) REFERENCES CLASSE(ID_CORSO, DATA_INIZIO) ON DELETE CASCADE
);


-- Docente
CREATE TABLE DOCENTE (
    CF_DOCENTE CHAR(16) PRIMARY KEY, -- Codice Fiscale, chiave primaria
    NOME VARCHAR(100),
    COGNOME VARCHAR(100),
    TIPO_CONTRATTO VARCHAR(50),
    DATA_ASSUNZIONE DATE
);

-- Assegnazione (Molti a Molti tra Classe e Docente)
CREATE TABLE ASSEGNAZIONE (
    CF_DOCENTE CHAR(16), -- Chiave primaria di Docente
    ID_CORSO INT, -- ID del corso
    DATA_INIZIO DATE, -- Data di inizio della classe
    CONSTRAINT PK_ASSEGNAZIONE PRIMARY KEY (CF_DOCENTE, ID_CORSO, DATA_INIZIO), -- Combinazione unica
    CONSTRAINT FK_ASSEGNAZIONE_DOCENTE FOREIGN KEY (CF_DOCENTE) REFERENCES DOCENTE(CF_DOCENTE) ON DELETE CASCADE,
    CONSTRAINT FK_ASSEGNAZIONE_CLASSE FOREIGN KEY (ID_CORSO, DATA_INIZIO) REFERENCES CLASSE(ID_CORSO, DATA_INIZIO) ON DELETE CASCADE
);

