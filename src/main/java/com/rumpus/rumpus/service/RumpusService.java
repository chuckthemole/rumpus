package com.rumpus.rumpus.service;

import com.rumpus.common.Service.AbstractService;
import com.rumpus.rumpus.data.IRumpusDao;
import com.rumpus.rumpus.models.RumpusModel;

public class RumpusService<MODEL extends RumpusModel<MODEL, ID>, ID,
        DAO extends IRumpusDao<MODEL, ID>>
        extends
            AbstractService<MODEL, ID, DAO>
        implements
            IRumpusService<MODEL, ID> {
    public RumpusService(DAO dao) {
        super(dao);
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toString'");
    }
}
