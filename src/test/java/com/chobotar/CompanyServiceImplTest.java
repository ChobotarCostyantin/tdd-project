package com.chobotar;

import org.junit.jupiter.api.*;

import java.util.List;
/*
    @author  User
    @project  tdd-project
    @class  CompanyServiceImplTest
    @version  1.0.0
    @since  13.03.2026 - 21.07
*/

class CompanyServiceImplTest {

    private final Company main = new Company(null, 2);
    private final Company book = new Company(main, 3);
    private final Company manager = new Company(main, 4);
    private final Company developer = new Company(manager, 8);
    private final Company design = new Company(manager, 6);
    private final Company lawyer = new Company(null, 1);

    private final List<Company> companies = List.of(main, book, manager, developer, design, lawyer);

    private final ICompanyService companyService = new CompanyServiceImpl();

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void whenCompanyIsNullThenNull() {
        Company result = companyService.getTopLevelParent(null);
        Assertions.assertNull(result);
    }

    @Test
    void whenCompanyHasNoParentItIsOnTop() {
        Company result = companyService.getTopLevelParent(main);
        Assertions.assertEquals(main, result);
    }

    @Test
    void whenCompanyIsSingleItIsOnTop() {
        Company result = companyService.getTopLevelParent(lawyer);
        Assertions.assertEquals(lawyer, result);
    }

    @Test
    void whenCompanyHasOneStepToTheTopThenFindTop() {
        Company result = companyService.getTopLevelParent(book);
        Assertions.assertEquals(main, result);
    }

    @Test
    void whenCompanyHasTwoStepsToTheTopThenFindTop() {
        Company result = companyService.getTopLevelParent(developer);
        Assertions.assertEquals(main, result);
    }

    @Test
    void whenTwoCompaniesHaveSameTopThenFindTop() {
        Company resultFirst = companyService.getTopLevelParent(design);
        Company resultSecond = companyService.getTopLevelParent(developer);
        Assertions.assertEquals(main, resultFirst);
        Assertions.assertEquals(main, resultSecond);
    }

    @Test
    void whenCompanyIsNullThenReturnZero() {
        long result = companyService.getEmployeeCountForCompanyAndChildren(null, companies);
        Assertions.assertEquals(0, result);
    }

    @Test
    void whenCompanyHasNoChildrenThenReturnCompanyEmployeesCount() {
        long result = companyService.getEmployeeCountForCompanyAndChildren(lawyer, companies);
        Assertions.assertEquals(lawyer.employeesCount(), result);
    }

    @Test
    void whenCompanyIsTopLevelThenReturnCountForItAndItsChildren() {
        long result = companyService.getEmployeeCountForCompanyAndChildren(main, companies);
        Assertions.assertEquals(main.employeesCount() + book.employeesCount() + manager.employeesCount() + developer.employeesCount() + design.employeesCount(), result);
    }

    @Test
    void whenCompanyIsMiddleLevelThenReturnCountForItAndItsChildren() {
        long result = companyService.getEmployeeCountForCompanyAndChildren(manager, companies);
        Assertions.assertEquals(manager.employeesCount() + developer.employeesCount() + design.employeesCount(), result);
    }

    @Test
    void whenCompanyIsLeafInHierarchyThenReturnOnlyItsEmployeesCount() {
        long result = companyService.getEmployeeCountForCompanyAndChildren(developer, companies);
        Assertions.assertEquals(developer.employeesCount(), result);
    }

    @Test
    void whenCompaniesListIsEmptyThenReturnOnlyTargetCompanyEmployeesCount() {
        long result = companyService.getEmployeeCountForCompanyAndChildren(main, List.of());
        Assertions.assertEquals(main.employeesCount(), result);
    }
}