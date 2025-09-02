class Teacher extends Member {
    public Teacher(int memberId, String name) {
        super(memberId, name);
    }

    public int getBorrowLimit() {
        return 5;
    }
}