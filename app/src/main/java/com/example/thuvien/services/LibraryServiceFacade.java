package com.example.thuvien.services;

import android.content.Context;

import com.example.thuvien.interfaces.AccountRepository;
import com.example.thuvien.interfaces.CatalogRepository;
import com.example.thuvien.interfaces.FineRepository;
import com.example.thuvien.interfaces.LibraryRepositoryFactory;
import com.example.thuvien.interfaces.LoanRepository;
import com.example.thuvien.models.ActivityLog;
import com.example.thuvien.models.Admin;
import com.example.thuvien.models.Author;
import com.example.thuvien.models.Book;
import com.example.thuvien.models.BookDetail;
import com.example.thuvien.models.BookDisplay;
import com.example.thuvien.models.MuonTra;
import com.example.thuvien.models.MuonTraFull;
import com.example.thuvien.models.TheThuVien;
import com.example.thuvien.models.Title;
import com.example.thuvien.models.XuPhat;
import com.example.thuvien.repository.DefaultLibraryRepositoryFactory;

import java.util.List;

public class LibraryServiceFacade {

    private final AccountRepository accountRepository;
    private final CatalogRepository catalogRepository;
    private final LoanRepository loanRepository;
    private final FineRepository fineRepository;

    // DESIGN PATTERN: Facade
    // Purpose: Provide a single, stable API for UI classes to access library use-cases.
    // Used in: Activities and Fragments handling admin and catalog features.
    // Benefit: Reduces coupling between UI classes and low-level repository classes.
    public LibraryServiceFacade(LibraryRepositoryFactory repositoryFactory) {
        this.accountRepository = repositoryFactory.createAccountRepository();
        this.catalogRepository = repositoryFactory.createCatalogRepository();
        this.loanRepository = repositoryFactory.createLoanRepository();
        this.fineRepository = repositoryFactory.createFineRepository();
    }

    public static LibraryServiceFacade createDefault(Context context) {
        return new LibraryServiceFacade(new DefaultLibraryRepositoryFactory(context));
    }

    public boolean addAdmin(Admin admin) {
        return accountRepository.addAdmin(admin);
    }

    public boolean updateAdmin(Admin admin) {
        return accountRepository.updateAdmin(admin);
    }

    public boolean deleteAdmin(String tenDangNhap) {
        return accountRepository.deleteAdmin(tenDangNhap);
    }

    public List<Admin> getAllAdmins() {
        return accountRepository.getAllAdmins();
    }

    public boolean addAccount(TheThuVien account) {
        return accountRepository.addAccount(account);
    }

    public boolean updateAccount(TheThuVien account) {
        return accountRepository.updateAccount(account);
    }

    public boolean disableAccount(String maThe) {
        return accountRepository.disableAccount(maThe);
    }

    public List<TheThuVien> getAllAccounts() {
        return accountRepository.getAllAccounts();
    }

    public boolean addBook(Book book) {
        return catalogRepository.addBook(book);
    }

    public boolean updateBook(Book book) {
        return catalogRepository.updateBook(book);
    }

    public boolean markBookAsLost(String maSach) {
        return catalogRepository.markBookAsLost(maSach);
    }

    public List<Book> getAllBooks() {
        return catalogRepository.getAllBooks();
    }

    public boolean addAuthor(Author author) {
        return catalogRepository.addAuthor(author);
    }

    public boolean updateAuthor(Author author) {
        return catalogRepository.updateAuthor(author);
    }

    public boolean deleteAuthor(String maTacGia) {
        return catalogRepository.deleteAuthor(maTacGia);
    }

    public List<Author> getAllAuthors() {
        return catalogRepository.getAllAuthors();
    }

    public boolean addTitle(Title title) {
        return catalogRepository.addTitle(title);
    }

    public boolean updateTitle(Title title) {
        return catalogRepository.updateTitle(title);
    }

    public boolean deleteTitle(String maTua) {
        return catalogRepository.deleteTitle(maTua);
    }

    public List<Title> getAllTitles() {
        return catalogRepository.getAllTitles();
    }

    public List<BookDisplay> getAllBookDisplays() {
        return catalogRepository.getAllBookDisplays();
    }

    public BookDetail getBookDetail(String maSach) {
        return catalogRepository.getBookDetail(maSach);
    }

    public boolean updateBookAuthors(String maSach, List<String> listMaTacGia) {
        return catalogRepository.updateBookAuthors(maSach, listMaTacGia);
    }

    public boolean ensureTitleAuthorLinks(String maTua, List<String> listMaTacGia) {
        return catalogRepository.ensureTitleAuthorLinks(maTua, listMaTacGia);
    }

    public List<String> getAuthorsByBook(String maSach) {
        return catalogRepository.getAuthorsByBook(maSach);
    }

    public List<ActivityLog> getAllActivityLogs() {
        return catalogRepository.getAllActivityLogs();
    }

    public boolean insertMuonTra(MuonTra muonTra, String maSach, String ngayTra, double soTienCoc, int daHoanTien) {
        return loanRepository.insertMuonTra(muonTra, maSach, ngayTra, soTienCoc, daHoanTien);
    }

    public List<MuonTraFull> getAllMuonTraFull() {
        return loanRepository.getAllMuonTraFull();
    }

    public boolean updateMuonTraRecord(MuonTra muonTra, String maSach, String ngayTra, double soTienCoc, int daHoanTien) {
        return loanRepository.updateMuonTraRecord(muonTra, maSach, ngayTra, soTienCoc, daHoanTien);
    }

    public boolean deleteMuonTra(String maPhieu) {
        return loanRepository.deleteMuonTra(maPhieu);
    }

    public boolean addXuPhatByMaPhieu(String maPhieu, String lyDo, double soTien) {
        return fineRepository.addXuPhatByMaPhieu(maPhieu, lyDo, soTien);
    }

    public boolean updateXuPhat(int maPhat, String lyDo, double soTien) {
        return fineRepository.updateXuPhat(maPhat, lyDo, soTien);
    }

    public boolean deleteXuPhat(int maPhat) {
        return fineRepository.deleteXuPhat(maPhat);
    }

    public List<XuPhat> getAllXuPhat() {
        return fineRepository.getAllXuPhat();
    }

    public String getMaPhieuByMaChiTiet(int maChiTiet) {
        return fineRepository.getMaPhieuByMaChiTiet(maChiTiet);
    }
}
