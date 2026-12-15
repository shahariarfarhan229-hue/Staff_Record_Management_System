void viewStaff() {
    FILE *fp = fopen(FILE_NAME, "rb");
    if (fp == NULL) { printf("\nNo records found!\n"); return; }

    struct Staff s;
    printf("\n----------------------------------------------------------------------------\n");
    printf("%-8s %-20s %-15s %-18s %-10s\n", "ID", "Name", "Department", "Designation", "Salary");
    printf("----------------------------------------------------------------------------\n");

    int count = 0;
    while (fread(&s, sizeof(struct Staff), 1, fp)) {
        printf("%-8d %-20s %-15s %-18s %.2f\n", s.id, s.name, s.department, s.designation, s.salary);
        count++;
    }
    if (count == 0) printf("No staff records available.\n");
    printf("----------------------------------------------------------------------------\n");
    fclose(fp);
}
