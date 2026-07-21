package com.pivotree.reverselogistics.tenant;

import org.hibernate.engine.jdbc.connections.internal.DatasourceConnectionProviderImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TenantConnectionProvider extends DatasourceConnectionProviderImpl {

    private static final String SET_TENANT_SQL = "SELECT set_config('app.current_tenant_id', ?, true)";

    @Override
    public Connection getConnection() throws SQLException {
        Connection connection = super.getConnection();
        applyCurrentTenant(connection);
        return connection;
    }

    private void applyCurrentTenant(Connection connection) throws SQLException {
        // set_config(..., true) is transaction-scoped (like SET LOCAL), so autocommit
        // must already be off before it runs, otherwise Postgres resets it immediately.
        if (connection.getAutoCommit()) {
            connection.setAutoCommit(false);
        }
        try (PreparedStatement statement = connection.prepareStatement(SET_TENANT_SQL)) {
            statement.setString(1, TenantContext.getCurrentTenant());
            statement.execute();
        }
    }
}
