package com.wss.demo.service;

import com.wss.demo.domain.Job;

import java.util.List;

public interface JobService {

    /*
     * 创建job
     * @param id
     * @return
    */
    public int insertJob(Job job);

    /*
     * 删除job
     * @param id
     * @return
     */
    public int deleteJob(int id);

    /*
     * 更新job
     * @param job
     * @return
     */
    public int updateJob(Job job);

    /*
     * 通过id查找job
     * @param id
     * @return
     */
    public Job selectJobById(int id);

    /*
     * 查找所有job
     * @param
     * @return
     */
    public List<Job> selectAllJob();
}