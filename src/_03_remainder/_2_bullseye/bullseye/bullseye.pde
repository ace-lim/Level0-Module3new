
void setup() {
 
  // set the size of your sketch
  size(1000, 1000);
}

void draw() {
  for (int i=900; i>0; i=i-100){
  
  //Starting with the largest ellipse, use a for loop to draw a bullseye with ellipses.
  if (i%200==0){
  fill(255,0,0);
  }
  else{
  fill(0,0,0);
  }
  circle(500,500,i);


}
  //Use an if statement and remainder to alternate the color of your rings.
  
  
}
