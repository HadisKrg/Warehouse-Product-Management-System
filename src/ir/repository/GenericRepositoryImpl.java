package ir.repository;

import ir.db.DatabaseConfig;
import ir.exception.DatabaseQueryException;
import ir.exception.EntityNotFoundException;
import ir.model.BaseModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public abstract class GenericRepositoryImpl<T extends BaseModel<ID>,ID> implements GenericRepository<T,ID>{
    @Override
    public ID save(T t) {
        try(Connection connection= DatabaseConfig.getConnection();
            PreparedStatement statement=connection.prepareStatement(
                    "insert into "+getTableName()+ getColumnsNames()+ "values" +getCountQuestionMark(),
                    Statement.RETURN_GENERATED_KEYS)) {
            setStatement(statement,t);
            statement.executeUpdate();
            try (ResultSet rs = statement.getGeneratedKeys()) {

                if (rs.next()) {
                    return (ID) rs.getObject(1);
                }

                throw new DatabaseQueryException("Generated id not found");
            }

        }catch (SQLException e){
            throw new DatabaseQueryException("Insertion failed:".concat(e.getMessage()));
        }
    }

    @Override
    public Optional<T> findById(ID id) throws EntityNotFoundException {
        try (Connection connection=DatabaseConfig.getConnection();
        PreparedStatement statement=connection.prepareStatement("select * from " +getTableName()+" where id=?;")){
            statement.setObject(1,id);
          try (ResultSet resultSet=statement.executeQuery()){
              if (resultSet.next()){
                  return Optional.of(mapResultSet(resultSet));
              }else throw new EntityNotFoundException(getTableName() + id+ " not found");
          }

        }catch (SQLException e){
            throw new DatabaseQueryException("Read table failed:".concat(e.getMessage()));
        }
    }

    @Override
    public List<T> findAll() {
        List<T> lists=new ArrayList<>();
        try (Connection connection=DatabaseConfig.getConnection();
        PreparedStatement statement=connection.prepareStatement("select * from "+ getTableName())){
            ResultSet resultSet=statement.executeQuery();
                while (resultSet.next()){
                    lists.add(mapResultSet(resultSet));
                }
                return lists;

        }catch (SQLException e){
            throw new DatabaseQueryException("Read " + getTableName()+" failed:".concat(e.getMessage()));
        }
    }

    @Override
    public void update(T t) throws EntityNotFoundException{
        try (Connection connection=DatabaseConfig.getConnection();
        PreparedStatement statement=connection.prepareStatement(
                "update "+getTableName()+" set " +getColumnsNames()+"= "+ getCountQuestionMark()+" where id=?;")){
            setStatementForUpdate(statement,t);
            int row= statement.executeUpdate();
            if (row == 0){
                throw new EntityNotFoundException(getTableName() +"whit id:" +t.getId() + "not found");
            }

        }catch (SQLException e){
            throw new DatabaseQueryException(getTableName() +" update failed:".concat(e.getMessage()));
        }
    }

    @Override
    public void delete(ID id) throws EntityNotFoundException{
        try (Connection connection=DatabaseConfig.getConnection();
        PreparedStatement statement=connection.prepareStatement("delete from " +getTableName()+" where id=?;")){
            statement.setObject(1,id);
           int row= statement.executeUpdate();
           if (row == 0){
               throw new EntityNotFoundException(getTableName() +"whit id:" +id + "not found");
           }

        }catch (SQLException e) {
            throw new DatabaseQueryException("Failed to delete:".concat(e.getMessage()));
        }
    }

    public abstract String getTableName();
    public abstract String getColumnsNames();
    public abstract String getCountQuestionMark();
    public abstract void setStatement(PreparedStatement ps,T t) throws SQLException;
    public abstract void setStatementForUpdate(PreparedStatement ps,T t) throws SQLException;
    public abstract T mapResultSet(ResultSet resultSet) throws SQLException;
}
