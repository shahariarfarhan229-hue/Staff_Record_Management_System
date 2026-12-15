int main() {
    int choice;
    while (1) {
        printf("\n====================================\n");
        printf("   STAFF RECORD MANAGEMENT SYSTEM   \n");
        printf("====================================\n");
        printf("1. Add New Staff\n2. View All Staff\n3. Search Staff by ID\n");
        printf("4. Update Staff Record\n5. Delete Staff Record\n6. Exit\n");
        printf("------------------------------------\n");
        printf("Enter your choice: ");
        scanf("%d", &choice);

        switch (choice) {
            case 1: addStaff(); break;
            case 2: viewStaff(); break;
            case 3: searchStaff(); break;
            case 4: updateStaff(); break;
            case 5: deleteStaff(); break;
            case 6: printf("Exiting program. Goodbye!\n"); exit(0);
            default: printf("Invalid choice! Enter 1-6.\n");
        }
    }
    return 0;
}
