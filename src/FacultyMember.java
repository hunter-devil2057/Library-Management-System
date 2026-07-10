class FacultyMember extends Member {
    public FacultyMember(String memberId, String name) {
        super(memberId, name);
    }

    public double calculateFine(int daysLate) {
        return daysLate * 2.0;
    }

    public String toString() {
        return super.toString() + " (Faculty)";
    }
}