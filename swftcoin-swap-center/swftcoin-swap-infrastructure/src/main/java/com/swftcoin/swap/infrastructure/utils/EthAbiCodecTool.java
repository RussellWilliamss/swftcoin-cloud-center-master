package com.swftcoin.swap.infrastructure.utils;

import org.web3j.abi.FunctionEncoder;
import org.web3j.abi.FunctionReturnDecoder;
import org.web3j.abi.TypeReference;
import org.web3j.abi.Utils;
import org.web3j.abi.datatypes.Function;
import org.web3j.abi.datatypes.Type;

import java.util.ArrayList;
import java.util.List;

/**
 * ABI codec
 */
public class EthAbiCodecTool {

    /**
     * Encode the function as inputData
     * @param functionName
     * @param inputTypes
     * @return
     */
    public static String getInputData(String functionName, Type... inputTypes){
        List<Type> inputTypeList = new ArrayList<>();
        for(Type type : inputTypes){
            inputTypeList.add(type);
        }

        Function function = new Function(functionName, inputTypeList, new ArrayList<>());
        return FunctionEncoder.encode(function);
    }


}
