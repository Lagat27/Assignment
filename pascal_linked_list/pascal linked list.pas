program LinkedList;

type
  NodePtr = ^Node;
  Node = record
    data: integer;
    next: NodePtr;
  end;

var
  head: NodePtr;

procedure Insert(data: integer);
var
  newNode, temp: NodePtr;
begin
  new(newNode);
  newNode^.data := data;
  newNode^.next := nil;

  if head = nil then
  begin
    head := newNode;
    exit;
  end;

  temp := head;
  while temp^.next <> nil do
    temp := temp^.next;

  temp^.next := newNode;
end;

procedure Delete(key: integer);
var
  temp, prev: NodePtr;
begin
  temp := head;

  if (temp <> nil) and (temp^.data = key) then
  begin
    head := temp^.next;
    dispose(temp);
    exit;
  end;

  while (temp <> nil) and (temp^.data <> key) do
  begin
    prev := temp;
    temp := temp^.next;
  end;

  if temp <> nil then
  begin
    prev^.next := temp^.next;
    dispose(temp);
  end;
end;

procedure Traverse;
var
  temp: NodePtr;
begin
  temp := head;
  while temp <> nil do
  begin
    writeln(temp^.data);
    temp := temp^.next;
  end;
end;

begin
  head := nil;
  Insert(10);
  Insert(20);
  Insert(30);
  Delete(20);
  Traverse;
end.
