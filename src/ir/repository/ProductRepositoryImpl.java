package ir.repository;

import ir.model.Product;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductRepositoryImpl extends GenericRepositoryImpl<Product,Long>{
    @Override
    public String getTableName() {
        return "product";
    }

    @Override
    public String getColumnsNames() {
        return "(name, price, quantity)";
    }

    @Override
    public String getCountQuestionMark() {
        return "(?,?,?)";
    }

    @Override
    public void setStatement(PreparedStatement ps, Product product) throws SQLException {
        ps.setString(1, product.getName());
        ps.setBigDecimal(2,product.getPrice());
        ps.setInt(3,product.getQuantity());
    }

    @Override
    public void setStatementForUpdate(PreparedStatement ps, Product product) throws SQLException {
        ps.setString(1, product.getName());
        ps.setBigDecimal(2,product.getPrice());
        ps.setInt(3,product.getQuantity());
        ps.setLong(4,product.getId());
    }

    @Override
    public Product mapResultSet(ResultSet resultSet) throws SQLException {
        return new Product(
                resultSet.getLong("id"),
                resultSet.getString("name"),
                resultSet.getBigDecimal("price"),
                resultSet.getInt("quantity")
        );
    }
}
