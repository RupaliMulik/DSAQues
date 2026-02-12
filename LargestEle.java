class LargestEle{
	
	public static void main(String[] args)
	{
		int[] arr={3,1,5,4,2};
		int large=arr[0];
		for(int i=1;i<arr.length-1;i++)
		{
			if(large<arr[i])
			{
				large=arr[i];		
			}	
		}
        System.out.println("largest value is:"+large);
     } 
    }