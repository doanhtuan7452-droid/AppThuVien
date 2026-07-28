package com.example.thuvien.interfaces;

public interface LibraryRepositoryFactory {

    // DESIGN PATTERN: Abstract Factory
    // Purpose: Centralize creation of repository families used by the application service layer.
    // Used in: LibraryServiceFacade
    // Benefit: Repository implementation changes do not ripple into UI classes.
    AccountRepository createAccountRepository();

    CatalogRepository createCatalogRepository();

    LoanRepository createLoanRepository();

    FineRepository createFineRepository();
}
