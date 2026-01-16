package h3;

public class H3_main {

	public static void main(String[] args) {
		int b [] = {4,1,89,4,1,6,6};
		int sortiert [] = mergeSort(b);
		for (int i = 0; i< sortiert.length; i++) {
			System.out.println(sortiert[i]);
		}
		
	}
	public static int []  mergeSort(int [] a) {
	if(a.length <= 1) return a;
		int x = a.length / 2;
	int linkeListe [] = new int [x]; 
			for (int i = 0 ; i < x; i++) {
				linkeListe [i] = a[i];
			}
	int rechteListe  []= new int [a.length -x];
			for (int i =x ; i < a.length; i++ ) {
				rechteListe [i-x] = a[i];
			}
	
	linkeListe = mergeSort(linkeListe);
	rechteListe = mergeSort(rechteListe);
	return merge(linkeListe,rechteListe); 

	}
	public static int [] merge (int [] a, int [] b) {
		int [] merged = new int [a.length + b.length];
		int j = 0;
		int i = 0;
		int k = 0;
		
		while (i<a.length && j< b.length) {
			if (a[i] <= b[j]) {
		        merged[k++] = a[i++];
		    } else {
		        merged[k++] = b[j++];
		    }
		}
		
		
		while (i < a.length) {
		    merged[k++] = a[i++];
		}
			while (j < b.length) {
		    merged[k++] = b[j++];
		}
		
		return merged;
					}
					
				
				
	}
