package com.example.thuvien.repository;

import android.content.Context;

import com.example.thuvien.database.AccountQueryDB;
import com.example.thuvien.database.MuonTraQueryDB;
import com.example.thuvien.database.MyQueryDB;
import com.example.thuvien.database.XuPhatQueryDB;
import com.example.thuvien.interfaces.AccountRepository;
import com.example.thuvien.interfaces.CatalogRepository;
import com.example.thuvien.interfaces.FineRepository;
import com.example.thuvien.interfaces.LibraryRepositoryFactory;
import com.example.thuvien.interfaces.LoanRepository;

public class DefaultLibraryRepositoryFactory implements LibraryRepositoryFactory {

    private final Context appContext;
    private AccountRepository accountRepository;
    private CatalogRepository catalogRepository;
    private LoanRepository loanRepository;
    private FineRepository fineRepository;

    // DESIGN PATTERN: Dependency Injection
    // Purpose: Inject shared application context to repository implementations.
    // Used in: LibraryServiceFacade constructor wiring
    // Benefit: Keeps object creation explicit and testable.
    public DefaultLibraryRepositoryFactory(Context context) {
        this.appContext = context.getApplicationContext();
    }

    @Override
    public synchronized AccountRepository createAccountRepository() {
        if (accountRepository == null) {
            accountRepository = new AccountQueryDB(appContext);
        }
        return accountRepository;
    }

    @Override
    public synchronized CatalogRepository createCatalogRepository() {
        if (catalogRepository == null) {
            catalogRepository = new MyQueryDB(appContext);
        }
        return catalogRepository;
    }

    @Override
    public synchronized LoanRepository createLoanRepository() {
        if (loanRepository == null) {
            loanRepository = new MuonTraQueryDB(appContext);
        }
        return loanRepository;
    }

    @Override
    public synchronized FineRepository createFineRepository() {
        if (fineRepository == null) {
            fineRepository = new XuPhatQueryDB(appContext);
        }
        return fineRepository;
    }
}
