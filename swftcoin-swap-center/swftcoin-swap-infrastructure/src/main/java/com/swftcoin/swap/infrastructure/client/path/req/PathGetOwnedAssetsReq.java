package com.swftcoin.swap.infrastructure.client.path.req;

import com.swftcoin.swap.api.request.path.GetOwnedAssetsReq;
import lombok.Data;

@Data
public class PathGetOwnedAssetsReq {

    private String owner;

    private Integer pageSize = 50;


    public static PathGetOwnedAssetsReq build(GetOwnedAssetsReq req) {
        PathGetOwnedAssetsReq pathGetOwnedAssetsReq = new PathGetOwnedAssetsReq();
        pathGetOwnedAssetsReq.setOwner(req.getOwner());
        pathGetOwnedAssetsReq.setPageSize(req.getPageSize());
        return pathGetOwnedAssetsReq;
    }
}
