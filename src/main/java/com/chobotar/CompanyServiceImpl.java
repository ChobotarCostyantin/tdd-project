package com.chobotar;

/*
    @author  User
    @project  tdd-project
    @class  CompanyServiceImpl
    @version  1.0.0
    @since  13.03.2026 - 21.06
*/

import java.util.List;

public class CompanyServiceImpl implements ICompanyService {
    @Override
    public Company getTopLevelParent(Company child) {
        if (child == null) {
            return null;
        } else if (child.parent() == null) {
            return child;
        } else {
            return getTopLevelParent(child.parent());
        }
    }

    @Override
    public long getEmployeeCountForCompanyAndChildren(Company company, List<Company> companies) {
        long count = 0;
        if (company != null) {
            count += company.employeesCount();
            for (Company child : companies) {
                if (child.parent() != null && child.parent().equals(company)) {
                    count += getEmployeeCountForCompanyAndChildren(child, companies);
                }
            }
        }
        return count;
    }
}
