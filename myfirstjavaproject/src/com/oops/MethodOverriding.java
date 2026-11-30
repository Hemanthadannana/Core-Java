package com.oops;

//-----Rules of Method Overriding
//1: Method name and parameters must be same

//2: Return type must be same or compatible
//   Also, Java supports Covariant Return Type.
//   Means:
//     If parent class return any object data type the child class method can return the same or sub data type 
//   ex: p--> Number return cheste ---  C -->Number/Byte/Double /Integer
//   ex: p-->Object --------- C -->String,StringBuffer r any other objects
//   ex: p--> String --------- C String only

//3: Method scope
//   P--> public ---- C--> public
//   P--> protected ---- C--> public/protected
//   P--> default---- C--> public/protected/default
//   P--> private ---- C--> No cannot override private

//4: Private methods cannot be overridden

//5: Final methods cannot be overridden

//6: Static methods are not overridden
//  Static methods class ki belong avuthayi, object runtime polymorphism ki kaadu.
//  method hiding

//7: Constructors cannot be overridden
//   Constructors inherit avvavu. Kabatti override kuda cheyyalem.



public class MethodOverriding {
	
	public static void main(String[] args) {
		
	}

}
