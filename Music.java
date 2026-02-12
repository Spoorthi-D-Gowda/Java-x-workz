class Music {`

    static boolean isConnected;
	
	static boolean onOrOff(){
	if (isConnected==false){
			isConnected= true;
			System.out.println("the music is  turned on..");
	}
	else if (isConnected==true){	
        isConnected = false;
			System.out.println("the music is  turned off..");
    }
	return isConnected;
 }
}