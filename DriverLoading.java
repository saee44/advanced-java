class DriverLoading{
	public static void main(String[]args){
		Class.forName("com.mysql.cj.jdbc.Driver");
	}

}

//this throws execption classNotfound beacuse we dont have mysql jar and havent added it to the path
//need to handle the execption too
//Class is inside lang pacakge 
//forname throws execption if class not found
//tht line loads .class of driver class
//then onece .class files are loaded in memory.staic block runs and in static block of driver it 
//creates object of the driver class
//this step is not necessary in new versions  