import java.util.Date;

public class Program {
    public static void main(String[] args) {
        CategoryQuestion categoryQuestion1 = new CategoryQuestion();
        categoryQuestion1.categoryId = 1;
        categoryQuestion1.categoryName = "Java";

        CategoryQuestion categoryQuestion2 = new CategoryQuestion();
        categoryQuestion2.categoryId = 2;
        categoryQuestion2.categoryName = "Net";

        CategoryQuestion categoryQuestion3 = new CategoryQuestion();
        categoryQuestion3.categoryId = 3;
        categoryQuestion3.categoryName = "SQL";

        Position position1 = new Position();
        position1.positionId = 1;
        position1.positionName = PositionName.DEV;

        Position position2 = new Position();
        position2.positionId = 2;
        position2.positionName = PositionName.TEST;

        Position position3 = new Position();
        position3.positionId = 3;
        position3.positionName = PositionName.PM;

        Department department1 = new Department();
        department1.departmentId = 1;
        department1.departmentName = "Development";

        Department department2 = new Department();
        department2.departmentId = 2;
        department2.departmentName = "Testing & QA";

        Department department3 = new Department();
        department3.departmentId = 3;
        department3.departmentName = "Project Management";

        TypeQuestion typeQuestion1 = new TypeQuestion();
        typeQuestion1.typeId = 1;
        typeQuestion1.typeName = TypeName.MULTIPLE_CHOICE;

        TypeQuestion typeQuestion2 = new TypeQuestion();
        typeQuestion2.typeId = 2;
        typeQuestion2.typeName = TypeName.ESSAY;

        TypeQuestion typeQuestion3 = new TypeQuestion();
        typeQuestion3.typeId = 3;
        typeQuestion3.typeName = TypeName.MULTIPLE_CHOICE;

        Account account1 = new Account();
        account1.accountId = 101;
        account1.email = "alice@company.com";
        account1.userName = "aliceD";
        account1.fullName = "Alice Dumbledore";
        account1.department = department1;
        account1.position = position1;
        account1.createDate = new Date();

        Account account2 = new Account();
        account2.accountId = 102;
        account2.email = "bob@company.com";
        account2.userName = "bobT";
        account2.fullName = "Bob Tester";
        account2.department = department2;
        account2.position = position2;
        account2.createDate = new Date();

        Account account3 = new Account();
        account3.accountId = 103;
        account3.email = "charlie@company.com";
        account3.userName = "charlieP";
        account3.fullName = "Charlie Potter";
        account3.department = department3;
        account3.position = position3;
        account3.createDate = new Date();

        Group group1 = new Group();
        group1.groupId = 1001;
        group1.groupName = "Java-Dev-Team";
        group1.creatorId = account1.accountId;
        group1.createDate = new Date();

        Group group2 = new Group();
        group2.groupId = 1002;
        group2.groupName = "QA-Squad-A";
        group2.creatorId = account2.accountId;
        group2.createDate = new Date();

        Group group3 = new Group();
        group3.groupId = 1003;
        group3.groupName = "Management-Team";
        group3.creatorId = account3.accountId;
        group3.createDate = new Date();

        Question question1 = new Question();
        question1.quesionId = 201;
        question1.content = "Which keyword is used to prevent method overriding?";
        question1.category = categoryQuestion1;
        question1.typeQuestion = typeQuestion1;
        question1.creatorId = account1.accountId;
        question1.createDate = new Date();

        Question question2 = new Question();
        question2.quesionId = 202;
        question2.content = "Explain the difference between UNION and UNION ALL in SQL.";
        question2.category = categoryQuestion2;
        question2.typeQuestion = typeQuestion2;
        question2.creatorId = account1.accountId;
        question2.createDate = new Date();

        Question question3 = new Question();
        question3.quesionId = 203;
        question3.content = "In Scrum, who is responsible for managing the Product Backlog?";
        question3.category = categoryQuestion3;
        question3.typeQuestion = typeQuestion1;
        question3.creatorId = account3.accountId;
        question3.createDate = new Date();

        Answer answer1 = new Answer();
        answer1.answerId = 401;
        answer1.content = "The keyword `final`.";
        answer1.question = question1;
        answer1.isCorrect = true;

        Answer answer2 = new Answer();
        answer2.answerId = 402;
        answer2.content = "The keyword `static`.";
        answer2.question = question1;
        answer2.isCorrect = false;

        Answer answer3 = new Answer();
        answer3.answerId = 403;
        answer3.content = "UNION returns distinct rows, while UNION ALL returns all rows, including duplicates.";
        answer3.question = question2;
        answer3.isCorrect = true;

        GroupAccount ga1 = new GroupAccount();
        ga1.group = group1;
        ga1.account = account1;
        ga1.joinDate = new Date();

        GroupAccount ga2 = new GroupAccount();
        ga2.group = group1;
        ga2.account = account2;
        ga2.joinDate = new Date();

        GroupAccount ga3 = new GroupAccount();
        ga3.group = group3;
        ga3.account = account3;
        ga3.joinDate = new Date();

        Exam exam1 = new Exam();
        exam1.examId = 301;
        exam1.code = 123456;
        exam1.title = "Java Midterm Exam";
        exam1.category = categoryQuestion1;
        exam1.duration = 60; // minutes
        exam1.creatorId = account1.accountId;
        exam1.createDate = new Date();

        Exam exam2 = new Exam();
        exam2.examId = 302;
        exam2.code = 654321;
        exam2.title = "SQL Proficiency Test";
        exam2.category = categoryQuestion2;
        exam2.duration = 45;
        exam2.creatorId = account2.accountId;
        exam2.createDate = new Date();

        Exam exam3 = new Exam();
        exam3.examId = 303;
        exam3.code = 987654;
        exam3.title = "Scrum Master Certification Prep";
        exam3.category = categoryQuestion3;
        exam3.duration = 90;
        exam3.creatorId = account3.accountId;
        exam3.createDate = new Date();

        ExamQuestion eq1 = new ExamQuestion();
        eq1.exam = exam1;
        eq1.question = question1;

        ExamQuestion eq2 = new ExamQuestion();
        eq2.exam = exam2;
        eq2.question = question2;

        ExamQuestion eq3 = new ExamQuestion();
        eq3.exam = exam3;
        eq3.question = question3;

        System.out.println("Thong tin Category 1");
        System.out.println("id: " + department1.departmentId);
        System.out.println("name: " + department1.departmentName);

        System.out.println("Category Question Info ");
        System.out.println("ID: " + categoryQuestion1.categoryId);
        System.out.println("Name: " + categoryQuestion1.categoryName);

        System.out.println("Position Info ");
        System.out.println("ID: " + position1.positionId);
        System.out.println("Name: " + position1.positionName);

        System.out.println("Department Info ");
        System.out.println("ID: " + department1.departmentId);
        System.out.println("Name: " + department1.departmentName);

        System.out.println("Type Question Info ");
        System.out.println("ID: " + typeQuestion1.typeId);
        System.out.println("Name: " + typeQuestion1.typeName);

        System.out.println("Account Info ");
        System.out.println("ID: " + account1.accountId);
        System.out.println("Email: " + account1.email);
        System.out.println("User Name: " + account1.userName);
        System.out.println("Full Name: " + account1.fullName);
        System.out.println("Department: " + account1.department.departmentName);
        System.out.println("Position: " + account1.position.positionName);
        System.out.println("Create Date: " + account1.createDate);

        System.out.println("Group Info ");
        System.out.println("ID: " + group1.groupId);
        System.out.println("Name: " + group1.groupName);
        System.out.println("Creator ID: " + group1.creatorId);
        System.out.println("Create Date: " + group1.createDate);

        System.out.println("Question Info ");
        System.out.println("ID: " + question1.quesionId);
        System.out.println("Content: " + question1.content);
        System.out.println("Category: " + question1.category.categoryName);
        System.out.println("Type: " + question1.typeQuestion.typeName);
        System.out.println("Creator ID: " + question1.creatorId);

        System.out.println("Answer Info ");
        System.out.println("ID: " + answer1.answerId);
        System.out.println("Content: " + answer1.content);
        System.out.println("Question: " + answer1.question.content);
        System.out.println("Is Correct: " + answer1.isCorrect);

        System.out.println("Group Account Info ");
        System.out.println("Group Name: " + ga1.group.groupName);
        System.out.println("User Name: " + ga1.account.userName);
        System.out.println("Join Date: " + ga1.joinDate);

        System.out.println("Exam Info ");
        System.out.println("ID: " + exam1.examId);
        System.out.println("Code: " + exam1.code);
        System.out.println("Title: " + exam1.title);
        System.out.println("Duration: " + exam1.duration + " mins");
        System.out.println("Create Date: " + exam1.createDate);

        System.out.println("Exam Question Info ");
        System.out.println("Exam Title: " + eq1.exam.title);
        System.out.println("Question Content: " + eq1.question.content);
    }
}
