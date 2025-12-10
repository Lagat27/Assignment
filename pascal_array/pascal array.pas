program ArrayExample;

var
  arr: array[1..10] of integer;
  size, i: integer;

begin
  arr[1] := 10;
  arr[2] := 20;
  arr[3] := 30;
  size := 3;

  
  size := size + 1;
  arr[size] := 40;

  
  for i := 2 to size - 1 do
    arr[i] := arr[i + 1];
  size := size - 1;

  
  for i := 1 to size do
    writeln(arr[i]);
end.
