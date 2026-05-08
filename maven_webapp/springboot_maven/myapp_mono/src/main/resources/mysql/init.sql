SET FOREIGN_KEY_CHECKS=0;

CREATE TABLE Admin (
    userName varchar(50),
    password varchar(50),
    PRIMARY KEY (userName)
);

CREATE TABLE User (
    userName varchar(50),
    password varchar(50),
    email varchar(50),
    phoneNumber varchar(50),
    PRIMARY KEY (userName)
);

CREATE TABLE Event (
    code varchar(10),
    eventName varchar(50),
    dateCreated Date,
    userName varchar(50),
    FOREIGN KEY (userName) REFERENCES User (userName),
    PRIMARY KEY (code)
);

CREATE TABLE Friends (
    code varchar(10),
    friendName varchar(50),
    acceptance boolean,
    FOREIGN KEY (friendName) REFERENCES User (userName),
    FOREIGN KEY (code) REFERENCES Event (code),
    PRIMARY KEY (friendName, code)
);

CREATE TABLE Item (
    code varchar(10),
    itemName varchar(50),
    itemPrice double,
    friendName varchar(50),
    FOREIGN KEY (friendName, code) REFERENCES Friends (friendName, code),
    FOREIGN KEY (code) REFERENCES Event (code),
    PRIMARY KEY (itemName, code)
);

CREATE TABLE Invite (
    eventName varchar(50),
    friendName varchar(50),
    itemName varchar(50),
    code varchar(10),
    FOREIGN KEY (code) REFERENCES Event (code),
    FOREIGN KEY (friendName, code) REFERENCES Friends (friendName, code),
    FOREIGN KEY (itemName, code) REFERENCES Item (itemName, code),
    PRIMARY KEY (eventName, friendName, itemName)
);

CREATE TABLE InviteFriend (
    transaction_id int AUTO_INCREMENT,
    code varchar(10),
    friendName varchar(50),
    invitedDate date,
    FOREIGN KEY (code) REFERENCES Event (code),
    FOREIGN KEY (friendName, code) REFERENCES Friends (friendName, code),
    PRIMARY KEY (transaction_id)
);

SET FOREIGN_KEY_CHECKS=1;

INSERT INTO User (userName, password, email, phoneNumber)
VALUES ("userA", "123456", "Kim@gmail.com", "000-123-456");
INSERT INTO User (userName, password, email, phoneNumber)
VALUES ("userB", "123456", "Chris@gmail.com", "000-456-456");
INSERT INTO User (userName, password, email, phoneNumber)
VALUES ("userC", "123456", "Bob@gmail.com", "000-789-456");
INSERT INTO User (userName, password, email, phoneNumber)
VALUES ("userD", "123456", "qwe@gmail.com", "000-321-456");

INSERT INTO Event (code, userName, eventName, dateCreated)
VALUES ("A", "userA", "GameNight", '2024-01-01');
INSERT INTO Event (code, userName, eventName, dateCreated)
VALUES ("B", "userB", "PlayNight", '2024-01-02');
INSERT INTO Event (code, userName, eventName, dateCreated)
VALUES ("C", "userC", "Evening", '2024-01-03');
INSERT INTO Event (code, userName, eventName, dateCreated)
VALUES ("D", "userD", "Sunday", '2024-01-04');

INSERT INTO Friends (code, friendName, acceptance)
VALUES ("A", "userB", True);
INSERT INTO Friends (code, friendName, acceptance)
VALUES ("A", "userC", False);
INSERT INTO Friends (code, friendName, acceptance)
VALUES ("A", "userD", False);

INSERT INTO Item (code, itemName, itemPrice, friendName)
VALUES ("A", "Pop", 5.4, "userB");
INSERT INTO Item (code, itemName, itemPrice, friendName)
VALUES ("A", "Coffee", 3.4, "userC");
INSERT INTO Item (code, itemName, itemPrice, friendName)
VALUES ("A", "Chips", 6.4, "userD");
