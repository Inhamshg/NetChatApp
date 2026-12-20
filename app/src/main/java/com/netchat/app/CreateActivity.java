package com.netchat.app;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.ClipData;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Bundle;
import android.text.*;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.OnProgressListener;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.io.File;
import java.io.InputStream;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class CreateActivity extends AppCompatActivity {
	
	public final int REQ_CD_FILEPICKER = 101;
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	private FirebaseStorage _firebase_storage = FirebaseStorage.getInstance();
	
	private Toolbar _toolbar;
	private AppBarLayout _app_bar;
	private CoordinatorLayout _coordinator;
	private FloatingActionButton _fab;
	private HashMap<String, Object> map = new HashMap<>();
	private String childkey = "";
	private String path = "";
	private HashMap<String, Object> chat = new HashMap<>();
	private String type = "";
	private boolean dark = false;
	
	private ArrayList<HashMap<String, Object>> listChat = new ArrayList<>();
	private ArrayList<HashMap<String, Object>> listMap = new ArrayList<>();
	private ArrayList<String> str = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout linear2;
	private LinearLayout linear_edit_info;
	private LinearLayout linear6;
	private LinearLayout linear8;
	private ImageView imageview1;
	private ImageView imageview2;
	private EditText edittext1;
	private LinearLayout linear4;
	private LinearLayout linear5;
	private ImageView imageview3;
	private TextView textview2;
	private TextView textview4;
	private EditText edittext2;
	private TextView textview5;
	private TextView textview6;
	private TextView textview1;
	private ListView listview1;
	
	private DatabaseReference Chat = _firebase.getReference("Chat");
	private ChildEventListener _Chat_child_listener;
	private Calendar date = Calendar.getInstance();
	private SharedPreferences data;
	private Intent intent = new Intent();
	private FirebaseAuth Auth;
	private OnCompleteListener<AuthResult> _Auth_create_user_listener;
	private OnCompleteListener<AuthResult> _Auth_sign_in_listener;
	private OnCompleteListener<Void> _Auth_reset_password_listener;
	private OnCompleteListener<Void> Auth_updateEmailListener;
	private OnCompleteListener<Void> Auth_updatePasswordListener;
	private OnCompleteListener<Void> Auth_emailVerificationSentListener;
	private OnCompleteListener<Void> Auth_deleteUserListener;
	private OnCompleteListener<Void> Auth_updateProfileListener;
	private OnCompleteListener<AuthResult> Auth_phoneAuthListener;
	private OnCompleteListener<AuthResult> Auth_googleSignInListener;
	private DatabaseReference Contas = _firebase.getReference("Contas");
	private ChildEventListener _Contas_child_listener;
	private Intent FilePicker = new Intent(Intent.ACTION_GET_CONTENT);
	private StorageReference Fotos = _firebase_storage.getReference("Fotos");
	private OnCompleteListener<Uri> _Fotos_upload_success_listener;
	private OnSuccessListener<FileDownloadTask.TaskSnapshot> _Fotos_download_success_listener;
	private OnSuccessListener _Fotos_delete_success_listener;
	private OnProgressListener _Fotos_upload_progress_listener;
	private OnProgressListener _Fotos_download_progress_listener;
	private OnFailureListener _Fotos_failure_listener;
	private TimerTask loading;
	private AlertDialog.Builder dialog;
	private SharedPreferences fordark;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.create);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1000);
		} else {
			initializeLogic();
		}
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1000) {
			initializeLogic();
		}
	}
	
	private void initialize(Bundle _savedInstanceState) {
		_app_bar = findViewById(R.id._app_bar);
		_coordinator = findViewById(R.id._coordinator);
		_toolbar = findViewById(R.id._toolbar);
		setSupportActionBar(_toolbar);
		getSupportActionBar().setDisplayHomeAsUpEnabled(true);
		getSupportActionBar().setHomeButtonEnabled(true);
		_toolbar.setNavigationOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _v) {
				onBackPressed();
			}
		});
		_fab = findViewById(R.id._fab);
		linear1 = findViewById(R.id.linear1);
		linear2 = findViewById(R.id.linear2);
		linear_edit_info = findViewById(R.id.linear_edit_info);
		linear6 = findViewById(R.id.linear6);
		linear8 = findViewById(R.id.linear8);
		imageview1 = findViewById(R.id.imageview1);
		imageview2 = findViewById(R.id.imageview2);
		edittext1 = findViewById(R.id.edittext1);
		linear4 = findViewById(R.id.linear4);
		linear5 = findViewById(R.id.linear5);
		imageview3 = findViewById(R.id.imageview3);
		textview2 = findViewById(R.id.textview2);
		textview4 = findViewById(R.id.textview4);
		edittext2 = findViewById(R.id.edittext2);
		textview5 = findViewById(R.id.textview5);
		textview6 = findViewById(R.id.textview6);
		textview1 = findViewById(R.id.textview1);
		listview1 = findViewById(R.id.listview1);
		data = getSharedPreferences("data", Activity.MODE_PRIVATE);
		Auth = FirebaseAuth.getInstance();
		FilePicker.setType("image/*");
		FilePicker.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		dialog = new AlertDialog.Builder(this);
		fordark = getSharedPreferences("darkmode", Activity.MODE_PRIVATE);
		
		linear6.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				dialog.setTitle("Change group type");
				if (type.equals("privado")) {
					dialog.setMessage("Do you want to make this group a public group?");
					dialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							textview6.setText("Public");
							type = "público";
						}
					});
					dialog.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							
						}
					});
				} else {
					dialog.setMessage("Do you want to make this group a private group?");
					dialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							textview6.setText("Public");
							type = "privado";
						}
					});
					dialog.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							
						}
					});
				}
				dialog.create().show();
			}
		});
		
		imageview1.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				startActivityForResult(FilePicker, REQ_CD_FILEPICKER);
			}
		});
		
		imageview2.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				startActivityForResult(FilePicker, REQ_CD_FILEPICKER);
			}
		});
		
		linear4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				startActivityForResult(FilePicker, REQ_CD_FILEPICKER);
			}
		});
		
		linear5.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				
			}
		});
		
		_fab.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (edittext1.getText().toString().equals("")) {
					SKUtil.showMessage(getApplicationContext(), "Enter group name");
				} else {
					if (path.equals("")) {
						if (childkey.equals("")) {
							_ProgresbarShow("Loading...");
							loading = new TimerTask() {
								@Override
								public void run() {
									runOnUiThread(new Runnable() {
										@Override
										public void run() {
											childkey = Chat.push().getKey();
											date = Calendar.getInstance();
											chat = new HashMap<>();
											chat.put("nome", data.getString("nome", ""));
											chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
											chat.put("eventos", " created the group".concat(edittext1.getText().toString().trim()));
											listChat.add(chat);
											map = new HashMap<>();
											map.put("nome", edittext1.getText().toString());
											map.put("imagem", "");
											map.put("último", data.getString("nome", ""));
											map.put("chat-key", childkey);
											map.put("descrição", "");
											map.put("administradores", FirebaseAuth.getInstance().getCurrentUser().getUid());
											map.put("banidos", "");
											map.put("total", "");
											map.put("membros", data.getString("membros", "").concat(FirebaseAuth.getInstance().getCurrentUser().getUid()));
											map.put("msg", " created the group".concat(edittext1.getText().toString()));
											map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
											map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
											map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
											map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
											map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
											map.put("visto", "false");
											map.put("chat", new Gson().toJson(listChat));
											map.put("tamanho", String.valueOf((long)(listChat.size())));
											map.put("eventos", " created the group".concat(edittext1.getText().toString()));
											map.put("mostrar_eventos", "true");
											map.put("mídia", "");
											map.put("tipo", type);
											Chat.child(childkey).updateChildren(map);
											intent.setClass(getApplicationContext(), HomeActivity.class);
											intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
											startActivity(intent);
											_ProgresbarDimiss();
										}
									});
								}
							};
							_timer.schedule(loading, (int)(2500));
						} else {
							_ProgresbarShow("Loading...");
							loading = new TimerTask() {
								@Override
								public void run() {
									runOnUiThread(new Runnable() {
										@Override
										public void run() {
											date = Calendar.getInstance();
											chat = new HashMap<>();
											chat.put("nome", data.getString("nome", ""));
											chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
											chat.put("eventos", " changed the group name ");
											listChat.add(chat);
											map = new HashMap<>();
											map.put("nome", edittext1.getText().toString().trim());
											map.put("descrição", edittext2.getText().toString().trim());
											map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
											map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
											map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
											map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
											map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
											map.put("visto", "false");
											map.put("chat", new Gson().toJson(listChat));
											map.put("tamanho", String.valueOf((long)(listChat.size())));
											map.put("eventos", " changed the group name");
											map.put("mostrar_eventos", "true");
											map.put("mídia", "");
											map.put("tipo", type);
											Chat.child(childkey).updateChildren(map);
											intent.setClass(getApplicationContext(), HomeActivity.class);
											intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
											startActivity(intent);
											_ProgresbarDimiss();
										}
									});
								}
							};
							_timer.schedule(loading, (int)(2500));
						}
					} else {
						Fotos.child(String.valueOf((long)(date.getTimeInMillis()))).putFile(Uri.fromFile(new File(path))).addOnFailureListener(_Fotos_failure_listener).addOnProgressListener(_Fotos_upload_progress_listener).continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
							@Override
							public Task<Uri> then(Task<UploadTask.TaskSnapshot> task) throws Exception {
								return Fotos.child(String.valueOf((long)(date.getTimeInMillis()))).getDownloadUrl();
							}}).addOnCompleteListener(_Fotos_upload_success_listener);
						_ProgresbarShow("Loading...");
					}
				}
			}
		});
		
		_Chat_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(childkey)) {
						if (_childValue.containsKey("nome")) {
							edittext1.setText(_childValue.get("nome").toString());
							if (!_childValue.get("imagem").toString().equals("")) {
								Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("imagem").toString())).into(imageview2);
							}
							if (!_childValue.get("chat").toString().equals("")) {
								listChat = new Gson().fromJson(_childValue.get("chat").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
							}
							type = _childValue.get("tipo").toString();
							if (_childValue.get("tipo").toString().equals("privado")) {
								textview6.setText("Private");
							} else {
								textview6.setText("Public");
							}
							edittext2.setText(_childValue.get("descrição").toString());
						}
						imageview1.setVisibility(View.GONE);
						imageview2.setVisibility(View.VISIBLE);
						linear_edit_info.setVisibility(View.VISIBLE);
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Chat.addChildEventListener(_Chat_child_listener);
		
		_Contas_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				if (data.getString("membros", "").contains(_childKey)) {
					try {
						if (!data.getString("banidos", "").contains(_childValue.get("uid").toString())) {
							date = Calendar.getInstance();
							map = new HashMap<>();
							map.put("nome", _childValue.get("nome").toString());
							map.put("foto", _childValue.get("foto").toString());
							map.put("email", _childValue.get("email").toString());
							map.put("uid", _childValue.get("uid").toString());
							map.put("tempo", String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (24 * (60 * 60000)))));
							map.put("data", _childValue.get("data").toString());
							map.put("hora", _childValue.get("hora").toString());
							listMap.add(map);
							_SortMap(listMap, "tempo", true, true);
							listview1.setAdapter(new Listview1Adapter(listMap));
							((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
							textview1.setText("Users (".concat(String.valueOf((long)(listMap.size())).concat(")")));
						}
					} catch(Exception _e){
					}
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Contas.addChildEventListener(_Contas_child_listener);
		
		_Fotos_upload_progress_listener = new OnProgressListener<UploadTask.TaskSnapshot>() {
			@Override
			public void onProgress(UploadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Fotos_download_progress_listener = new OnProgressListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onProgress(FileDownloadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Fotos_upload_success_listener = new OnCompleteListener<Uri>() {
			@Override
			public void onComplete(Task<Uri> _param1) {
				final String _downloadUrl = _param1.getResult().toString();
				try {
					if (childkey.equals("")) {
						chat = new HashMap<>();
						chat.put("nome", data.getString("nome", ""));
						chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
						chat.put("eventos", "created the group".concat(edittext1.getText().toString()));
						listChat.add(chat);
						childkey = Chat.push().getKey();
						date = Calendar.getInstance();
						map = new HashMap<>();
						map.put("nome", edittext1.getText().toString().trim());
						map.put("imagem", _downloadUrl);
						map.put("último", data.getString("nome", ""));
						map.put("chat-key", childkey);
						map.put("descrição", "");
						map.put("administradores", FirebaseAuth.getInstance().getCurrentUser().getUid());
						map.put("banidos", "");
						map.put("total", "");
						map.put("membros", data.getString("membros", "").concat(FirebaseAuth.getInstance().getCurrentUser().getUid()));
						map.put("msg", "created the group".concat(edittext1.getText().toString()));
						map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
						map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
						map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
						map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
						map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
						map.put("visto", "false");
						map.put("chat", new Gson().toJson(listChat));
						map.put("tamanho", String.valueOf((long)(listChat.size())));
						map.put("eventos", data.getString("nome", "").concat("created the group".concat(edittext1.getText().toString().trim())));
						map.put("mostrar_eventos", "true");
						map.put("mídia", "");
						map.put("tipo", type);
						Chat.child(childkey).updateChildren(map);
						intent.setClass(getApplicationContext(), HomeActivity.class);
						intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(intent);
						_ProgresbarDimiss();
					} else {
						date = Calendar.getInstance();
						chat = new HashMap<>();
						chat.put("nome", data.getString("nome", ""));
						chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
						chat.put("eventos", " changed the group image");
						listChat.add(chat);
						map = new HashMap<>();
						map.put("imagem", _downloadUrl);
						map.put("descrição", edittext2.getText().toString());
						map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
						map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
						map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
						map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
						map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
						map.put("visto", "false");
						map.put("chat", new Gson().toJson(listChat));
						map.put("tamanho", String.valueOf((long)(listChat.size())));
						map.put("eventos", " changed the group image");
						map.put("mostrar_eventos", "true");
						map.put("mídia", "");
						map.put("tipo", type);
						Chat.child(childkey).updateChildren(map);
						intent.setClass(getApplicationContext(), HomeActivity.class);
						intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(intent);
						_ProgresbarDimiss();
					}
				} catch(Exception _e){
				}
			}
		};
		
		_Fotos_download_success_listener = new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onSuccess(FileDownloadTask.TaskSnapshot _param1) {
				final long _totalByteCount = _param1.getTotalByteCount();
				
			}
		};
		
		_Fotos_delete_success_listener = new OnSuccessListener() {
			@Override
			public void onSuccess(Object _param1) {
				
			}
		};
		
		_Fotos_failure_listener = new OnFailureListener() {
			@Override
			public void onFailure(Exception _param1) {
				final String _message = _param1.getMessage();
				
			}
		};
		
		Auth_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		Auth_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Auth_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Auth_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Auth_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		android.graphics.drawable.GradientDrawable DIFDJEJ = new android.graphics.drawable.GradientDrawable();
		DIFDJEJ.setColor(Color.parseColor("#FF2196F3"));
		DIFDJEJ.setCornerRadius(100);
		imageview1.setBackground(DIFDJEJ);
		
		android.graphics.drawable.GradientDrawable IGGAGAC = new android.graphics.drawable.GradientDrawable();
		IGGAGAC.setColor(Color.parseColor("#FF2196F3"));
		IGGAGAC.setCornerRadius(100f);
		imageview2.setClipToOutline(true);
		imageview2.setBackground(IGGAGAC);
		imageview2.setVisibility(View.GONE);
		linear_edit_info.setVisibility(View.GONE);
		textview6.setText("Private");
		type = "privado";
		setTitle("Create group");
		childkey = data.getString("chat-key", "");
	}
	private ProgressDialog prog;
	{
	}
	
	@Override
	protected void onActivityResult(int _requestCode, int _resultCode, Intent _data) {
		super.onActivityResult(_requestCode, _resultCode, _data);
		
		switch (_requestCode) {
			case REQ_CD_FILEPICKER:
			if (_resultCode == Activity.RESULT_OK) {
				ArrayList<String> _filePath = new ArrayList<>();
				if (_data != null) {
					if (_data.getClipData() != null) {
						for (int _index = 0; _index < _data.getClipData().getItemCount(); _index++) {
							ClipData.Item _item = _data.getClipData().getItemAt(_index);
							_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _item.getUri()));
						}
					}
					else {
						_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _data.getData()));
					}
				}
				path = _filePath.get((int)(0));
				imageview2.setImageBitmap(FileUtil.decodeSampleBitmapFromPath(path, 1024, 1024));
				imageview1.setVisibility(View.GONE);
				imageview2.setVisibility(View.VISIBLE);
			}
			else {
				
			}
			break;
			default:
			break;
		}
	}
	
	@Override
	public void onStart() {
		super.onStart();
		if (fordark.getString("darkmode", "").equals("true")) {
			dark = true;
			dialog = new
			AlertDialog.Builder(CreateActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_DARK);
			linear1.setBackgroundColor(0xFF1A1A1A);
			linear2.setBackgroundColor(0xFF212121);
			linear8.setBackgroundColor(0xFF212121);
			linear4.setBackgroundColor(0xFF212121);
			linear5.setBackgroundColor(0xFF212121);
			linear6.setBackgroundColor(0xFF212121);
			textview1.setTextColor(0xFFFFFFFF);
			textview5.setTextColor(0xFFFFFFFF);
			textview4.setTextColor(0xFFFFFFFF);
			edittext1.setTextColor(0xFFEEEEEE);
			edittext2.setTextColor(0xFFEEEEEE);
			getWindow().setStatusBarColor(0xFF212121);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF212121));
		} else {
			fordark.edit().putString("darkmode", "false").commit();
			dark = false;
			dialog = new
			AlertDialog.Builder(CreateActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_LIGHT);
			linear1.setBackgroundColor(0xFF757575);
			linear2.setBackgroundColor(0xFFFFFFFF);
			linear8.setBackgroundColor(0xFFFFFFFF);
			linear4.setBackgroundColor(0xFFFFFFFF);
			linear5.setBackgroundColor(0xFFFFFFFF);
			linear6.setBackgroundColor(0xFFFFFFFF);
			textview1.setTextColor(0xFF000000);
			textview5.setTextColor(0xFF000000);
			textview4.setTextColor(0xFF000000);
			edittext1.setTextColor(0xFF212121);
			edittext2.setTextColor(0xFF212121);
			getWindow().setStatusBarColor(0xFF5294C3);
			getSupportActionBar().setBackgroundDrawable(new ColorDrawable(0xFF5294C3));
		}
	}
	public void _SortMap(final ArrayList<HashMap<String, Object>> _listMap, final String _key, final boolean _isNumber, final boolean _Ascending) {
		final Object _keyObject = _key;
		Collections.sort(_listMap, new Comparator<HashMap<String,Object>>(){
			public int compare(HashMap<String,Object> _compareMap1, HashMap<String,Object> _compareMap2){
				if (_isNumber) {
					int _count1 = Integer.valueOf(_compareMap1.get(_key).toString());
					int _count2 = Integer.valueOf(_compareMap2.get(_key).toString());
					if (_Ascending) {
						return _count1 < _count2 ? -1 : _count1 < _count2 ? 1 : 0;
					} else {
						return _count1 > _count2 ? -1 : _count1 > _count2 ? 1 : 0;
					}
				} else {
					if (_Ascending) {
						return (_compareMap1.get(_key).toString()).compareTo(_compareMap2.get(_key).toString());
					} else {
						return (_compareMap2.get(_key).toString()).compareTo(_compareMap1.get(_key).toString());
					}
				}
			}});
		///Use true or false blocks if sorting number of listmap
	}
	
	
	public void _ProgresbarShow(final String _title) {
		prog = new ProgressDialog(CreateActivity.this);
		prog.setMax(100);
		prog.setMessage(_title);
		prog.setIndeterminate(true);
		prog.setCancelable(false);
		prog.show();
	}
	
	
	public void _ProgresbarDimiss() {
		if(prog != null)
		{
			prog.dismiss();
		}
	}
	
	public class Listview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.layout_list_users, null);
			}
			
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final ImageView imageview1 = _view.findViewById(R.id.imageview1);
			final LinearLayout linear2 = _view.findViewById(R.id.linear2);
			final TextView textview3 = _view.findViewById(R.id.textview3);
			final ImageView imageview2 = _view.findViewById(R.id.imageview2);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final TextView textview2 = _view.findViewById(R.id.textview2);
			final TextView textview1 = _view.findViewById(R.id.textview1);
			
			imageview1.setImageResource(R.drawable.icon_user_profile);
			textview1.setText(_data.get((int)_position).get("nome").toString());
			android.graphics.drawable.GradientDrawable IABHDBA = new android.graphics.drawable.GradientDrawable();
			IABHDBA.setColor(Color.parseColor("#ffffff"));
			IABHDBA.setCornerRadius(100f);
			imageview1.setClipToOutline(true);
			imageview1.setBackground(IABHDBA);
			
			if (_data.get((int)_position).get("foto").toString().equals("")) {
				
			} else {
				Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("foto").toString())).into(imageview1);
			}
			if (Double.parseDouble(_data.get((int)_position).get("tempo").toString()) == 0) {
				textview2.setText("Last seen".concat(_data.get((int)_position).get("hora").toString()));
			} else {
				if (Double.parseDouble(_data.get((int)_position).get("tempo").toString()) < 2) {
					textview2.setText("Last seen yesterday".concat(_data.get((int)_position).get("hora").toString()));
				} else {
					textview2.setText("Last seen".concat(_data.get((int)_position).get("data").toString()));
				}
			}
			imageview2.setVisibility(View.GONE);
			textview3.setVisibility(View.GONE);
			if (fordark.getString("darkmode", "").equals("true")) {
				dark = true;
				linear1.setBackgroundColor(0xFF212121);
				textview1.setTextColor(0xFFFFFFFF);
			} else {
				fordark.edit().putString("darkmode", "false").commit();
				dark = false;
				linear1.setBackgroundColor(0xFFEEEEEE);
				textview1.setTextColor(0xFF000000);
			}
			
			return _view;
		}
	}
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}