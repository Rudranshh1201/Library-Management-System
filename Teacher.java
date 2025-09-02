class Student extends Member {
    public Student(int memberId, String name) {
        super(memberId, name);
    }

    public int getBorrowLimit() {
        return 3;
    }
}