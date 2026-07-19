package ir.repository;

import ir.model.Supplier;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SupplierRepositoryImpl extends GenericRepositoryImpl<Supplier,Long>{
    @Override
    public String getTableName() {
        return "supplier";
    }

    @Override
    public String getColumnsNames() {
        return "(company_name, phone) ";
    }

    @Override
    public String getCountQuestionMark() {
        return "(?,?)";
    }

    @Override
    public void setStatement(PreparedStatement ps, Supplier supplier) throws SQLException {
        ps.setString(1,supplier.getCompanyName());
        ps.setString(2,supplier.getPhone());
    }

    @Override
    public void setStatementForUpdate(PreparedStatement ps, Supplier supplier) throws SQLException {
        ps.setString(1,supplier.getCompanyName());
        ps.setString(2,supplier.getPhone());
        ps.setLong(3,supplier.getId());
    }

    @Override
    public Supplier mapResultSet(ResultSet resultSet) throws SQLException {
        return new Supplier(
                resultSet.getLong("id"),
                resultSet.getString("company_name"),
                resultSet.getString("phone")
        );
    }
}
