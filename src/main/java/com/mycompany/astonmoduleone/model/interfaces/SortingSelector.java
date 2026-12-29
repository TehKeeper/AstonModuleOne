/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.astonmoduleone.model.interfaces;

import com.mycompany.astonmoduleone.view.enums.FieldSortMode;
import com.mycompany.astonmoduleone.view.enums.SortingMode;

/**
 *
 * @author lexme
 */
public interface SortingSelector {

    public void sortBy(FieldSortMode fieldSortType);

    public void sortWith(SortingMode sortingType);
    
}
