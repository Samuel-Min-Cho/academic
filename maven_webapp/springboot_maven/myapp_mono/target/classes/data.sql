Insert Into User (userName, password, email, phoneNumber)
Values ("userA", "123456", "Kim@gamil.com","000-123-456");
Insert Into User (userName, password, email, phoneNumber)
Values ("userB", "123456", "Chris@gamil.com","000-456-456");
Insert Into User (userName, password, email, phoneNumber)
Values ("userC", "123456", "Bob@gamil.com","000-789-456");
Insert Into User (userName, password, email, phoneNumber)
Values ("userD", "123456", "qwe@gamil.com","000-321-456");

Insert Into Event (code,userName, eventName, dateCreated)
Values ("A", "userA", "GameNight", '2024-01-01');
Insert Into Event (code, userName, eventName, dateCreated)
Values ("B", "userB", "PlayNight", '2024-01-02');
Insert Into Event (code,userName, eventName, dateCreated)
Values ("C","userC", "Evening", '2024-01-03');
Insert Into Event (code,userName, eventName, dateCreated)
Values ("D", "userD", "Sunday", '2024-01-04');

Insert Into Friends (code, friendName, acceptance)
Values ("A", "userB", True);
Insert Into Friends (code, friendName, acceptance)
Values ("A", "userC", False);
Insert Into Friends (code, friendName, acceptance)
Values ("A", "userD", False);

Insert Into Item (code, itemName, itemPrice, friendName)
Values ("A","Pop", 5.4,"userB");
Insert Into Item (code, itemName, itemPrice, friendName)
Values ("A","Coffee", 3.4,"userC");
Insert Into Item (code, itemName, itemPrice, friendName)
Values ("A", "Chips", 6.4,"userD");
