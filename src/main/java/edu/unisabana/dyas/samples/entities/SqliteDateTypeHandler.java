package edu.unisabana.dyas.samples.entities;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;

import java.sql.*;
import java.text.SimpleDateFormat;

@MappedTypes(java.sql.Date.class)
public class SqliteDateTypeHandler extends BaseTypeHandler<java.sql.Date> {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, java.sql.Date parameter, JdbcType jdbcType) throws SQLException {
        ps.setString(i, sdf.format(parameter));
    }

    @Override
    public java.sql.Date getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return parse(rs.getString(columnName));
    }

    @Override
    public java.sql.Date getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        return parse(rs.getString(columnIndex));
    }

    @Override
    public java.sql.Date getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return parse(cs.getString(columnIndex));
    }

    private java.sql.Date parse(String value) throws SQLException {
        if (value == null) return null;
        try {
            java.util.Date parsed = sdf.parse(value);
            return new java.sql.Date(parsed.getTime());
        } catch (Exception e) {
            throw new SQLException("Cannot parse date: " + value, e);
        }
    }
}