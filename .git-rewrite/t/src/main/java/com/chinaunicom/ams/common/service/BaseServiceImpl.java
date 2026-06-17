package com.chinaunicom.ams.common.service;

import tk.mybatis.mapper.common.BaseMapper;

import javax.persistence.OptimisticLockException;
import java.util.List;

/**
 * @param <T>
 * @ClassName: BaseServiceImpl
 */
public abstract class BaseServiceImpl<T> implements BaseService<T> {

    protected abstract BaseMapper<T> getBaseMapper();

    @Override
    public List<T> query(T record) {
        return this.getBaseMapper().select(record);
    }

    @Override
    public T queryById(long id) {
        return this.getBaseMapper().selectByPrimaryKey(id);
    }

    @Override
    public List<T> queryAll() {
        return this.getBaseMapper().selectAll();
    }

    @Override
    public T queryOne(T record) {
        return this.getBaseMapper().selectOne(record);
    }

    @Override
    public int queryCount(T record) {
        return this.getBaseMapper().selectCount(record);
    }

    @Override
    public int add(T record) {
        int count = this.getBaseMapper().insert(record);
        return count;
    }

    @Override
    public int addSelective(T record) {
        int count = this.getBaseMapper().insertSelective(record);
        return count;
    }

    @Override
    public int updateById(T record) {
        int count = this.getBaseMapper().updateByPrimaryKey(record);
        if (count <= 0) {
            throw new OptimisticLockException("根据ID更新实体失败");
        }
        return count;
    }

    @Override
    public int updateByIdSelective(T record) {
        int count = this.getBaseMapper().updateByPrimaryKeySelective(record);
        if (count <= 0) {
            throw new OptimisticLockException("根据ID更新实体失败");
        }
        return count;
    }

    @Override
    public int deleteById(long id) {
        return this.getBaseMapper().deleteByPrimaryKey(id);
    }

}
