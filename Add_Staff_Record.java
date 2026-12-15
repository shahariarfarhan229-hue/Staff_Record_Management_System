void addStaff() {
    FILE *fp = fopen(FILE_NAME, "ab");
    if (fp == NULL) { printf("Error opening file!\n"); return; }

    struct Staff s;
    printf("\n--- Add New Staff ---\n");
    printf("Enter Staff ID: ");
    scanf("%d", &s.id);
    getchar(); // Clear newline buffer

    printf("Enter Full Name: ");
    fgets(s.name, sizeof(s.name), stdin);
    s.name[strcspn(s.name, "\n")] = 0;

    printf("Enter Department: ");
    fgets(s.department, sizeof(s.department), stdin);
    s.department[strcspn(s.department, "\n")] = 0;

    printf("Enter Designation: ");
    fgets(s.designation, sizeof(s.designation), stdin);
    s.designation[strcspn(s.designation, "\n")] = 0;

    printf("Enter Salary: ");
    scanf("%f", &s.salary);

    fwrite(&s, sizeof(struct Staff), 1, fp);
    fclose(fp);
    printf("Staff record added successfully!\n");
}
