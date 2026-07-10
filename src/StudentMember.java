class StudentMember extends Member {
    public StudentMember(String memberId, String name) {
        super(memberId, name);
    }

    public double calculateFine(int daysLate) {
        return daysLate * 5.0;
    }

    public String toString() {
        return super.toString() + " (Student)";
    }
}