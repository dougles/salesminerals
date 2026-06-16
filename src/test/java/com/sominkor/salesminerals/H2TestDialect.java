package com.sominkor.salesminerals;

import org.hibernate.dialect.H2Dialect;
import org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;
import org.hibernate.type.SqlTypes;

public class H2TestDialect extends H2Dialect {

    public H2TestDialect(DialectResolutionInfo info) {
        super(info);
    }

    @Override
    public String columnType(int sqlTypeCode) {
        if (sqlTypeCode == SqlTypes.TINYINT) {
            return "smallint";
        }
        return super.columnType(sqlTypeCode);
    }
}
