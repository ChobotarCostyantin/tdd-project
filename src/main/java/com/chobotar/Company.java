package com.chobotar;

/*
    @author  User
    @project  tdd-project
    @class  Company
    @version  1.0.0
    @since  13.03.2026 - 21.02
*/

/**
 * @param parent parent for this company nullable, when there is no parent for this company
 */
public record Company(Company parent, long employeesCount) {
}
