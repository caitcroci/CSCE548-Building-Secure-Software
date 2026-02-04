public class Main {
    public static void main(String[] args) throws Exception {
        MatcherDAO dao = new MatcherDAO();

        // CREATE
        dao.createStudent(new Student(0, "Test Student"));
        dao.createSkill(new Skill(0, "Java"));

        // READ
        System.out.println(dao.getStudentById(20).getName());
        System.out.println(dao.getAllSkills().size());

        // UPDATE
        Student s = dao.getStudentById(1);
        s.setName("Updated Name");
        dao.updateStudent(s);

        // DELETE
        dao.deleteSkill(1);

        System.out.println("Data layer test complete.");
    }
}
