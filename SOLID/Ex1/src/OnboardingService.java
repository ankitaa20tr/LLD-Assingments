public class OnboardingService {
    private final StudentRepository repository;
    private final RawInputParser parser;
    private final OnboardingValidator validator;
    private final OnboardingPrinter printer;

    public OnboardingService(StudentRepository repository, RawInputParser parser,
                             OnboardingValidator validator, OnboardingPrinter printer) {
        this.repository = repository;
        this.parser = parser;
        this.validator = validator;
        this.printer = printer;
    }

    public void registerFromRawInput(String raw) {
        printer.printInput(raw);

        ParsedInput parsed = parser.parse(raw);
        ValidationResult validation = validator.validate(parsed);

        if (!validation.ok) {
            printer.printErrors(validation.errors);
            return;
        }

        String id = IdUtil.nextStudentId(repository.count());
        StudentRecord rec = new StudentRecord(id, parsed.name, parsed.email, parsed.phone, parsed.program);

        repository.save(rec);

        printer.printConfirmation(rec, id, repository.count());
    }
}
